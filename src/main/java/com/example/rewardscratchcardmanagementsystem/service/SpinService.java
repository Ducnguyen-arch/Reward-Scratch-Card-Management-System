package com.example.rewardscratchcardmanagementsystem.service;

import com.example.rewardscratchcardmanagementsystem.dto.SpinResultDto;
import com.example.rewardscratchcardmanagementsystem.entity.SpinHistory;
import com.example.rewardscratchcardmanagementsystem.entity.SpinResult;
import com.example.rewardscratchcardmanagementsystem.entity.UserSpin;
import com.example.rewardscratchcardmanagementsystem.repository.SpinRepository;
import com.example.rewardscratchcardmanagementsystem.repository.UserSpinRepository;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class SpinService {

    private static final Logger logger = LoggerFactory.getLogger(SpinService.class);

    private final SpinRepository spinRepository;
    private final UserSpinRepository userSpinRepository;

    @Nullable
    private final Counter spinCounter;
    @Nullable
    private final Counter winCounter;

    @Value("${reward-scratch-card-management-system.spin.win-rate:0.3}")
    private double winRate;

    @Value("${reward-scratch-card-management-system.spin.max-spins-per-user-per-day:2}")
    private int maxSpinsPerDay;

    public SpinService(SpinRepository spinRepository,
                       UserSpinRepository userSpinRepository,
                       @Nullable MeterRegistry meterRegistry) {
        this.spinRepository = spinRepository;
        this.userSpinRepository = userSpinRepository;

        if (meterRegistry != null) {
            this.spinCounter = Counter.builder("spin_total_manage")
                    .description("Tổng số lượt quay")
                    .register(meterRegistry);
            this.winCounter = Counter.builder("spin_wins_manage")
                    .description("Tổng số lượt quay thắng")
                    .register(meterRegistry);
        } else {
            this.spinCounter = null;
            this.winCounter = null;
        }
    }

    @Transactional
    public SpinResultDto spinResultDto(String userId, String ipAddress) {
        LocalDateTime timeToday = LocalDateTime.now();
        logger.info("Người dùng {} quay thưởng từ IP {}", userId, ipAddress);

        int remainingSpins = getRemainSpins(userId, timeToday);
        if (remainingSpins <= 0) {
            logger.warn("Người dùng {} đã hết lượt quay trong ngày {}", userId, timeToday);
            return SpinResultDto.Hetluotquay();
        }

        SpinResult result = generateSpinResult();

        // Lưu lịch sử quay
        SpinHistory spinHistory = new SpinHistory(userId, result, ipAddress);
        spinRepository.save(spinHistory);

        // Cập nhật lượt quay
        updateSpinCount(userId, result == SpinResult.WIN);

        // Thống kê nếu có counter
        if (spinCounter != null) spinCounter.increment();
        if (winCounter != null && result == SpinResult.WIN) winCounter.increment();

        logger.info("User {} kết quả quay: {}, còn lại: {}", userId, result, remainingSpins - 1);

        return result == SpinResult.WIN
                ? SpinResultDto.win(remainingSpins - 1)
                : SpinResultDto.lose(remainingSpins - 1);
    }

    private SpinResult generateSpinResult() {
        double spinRandom = ThreadLocalRandom.current().nextDouble();
        return spinRandom < winRate ? SpinResult.WIN : SpinResult.LOSED;
    }

    public int getRemainSpins(String userId) {
        return getRemainSpins(userId, LocalDateTime.now());
    }

    private int getRemainSpins(String userId, LocalDateTime localDateTime) {
        Optional<UserSpin> optionalRecord = userSpinRepository.findByUserIdAndLocalDateTime(userId, LocalDateTime.now());
        int spinsToday = optionalRecord.map(UserSpin::getSpinsToday).orElse(0);
        return Math.max(0, maxSpinsPerDay - spinsToday);
    }

    private void updateSpinCount(String userId, boolean win) {
        UserSpin record = userSpinRepository.findByUserIdAndLocalDateTime(userId, LocalDateTime.now())
                .orElse(new UserSpin(userId, LocalDateTime.now()));

        record.setSpinsToday(record.getSpinsToday() + 1);
        if (win) {
            record.setCanClaim(true);
        }

        userSpinRepository.save(record);
    }

    public boolean isConditionKeyToClaim(String userId) {
        return userSpinRepository.findByUserIdAndLocalDateTime(userId, LocalDateTime.now())
                .map(UserSpin::isCanClaim)
                .orElse(false);
    }

    public void removeWinCondition(String userId) {
        userSpinRepository.findByUserIdAndLocalDateTime(userId, LocalDateTime.now()).ifPresent(record -> {
            record.setCanClaim(false);
            userSpinRepository.save(record);
        });
    }
}
