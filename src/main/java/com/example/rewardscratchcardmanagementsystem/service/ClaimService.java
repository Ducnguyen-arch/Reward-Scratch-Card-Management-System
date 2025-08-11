package com.example.rewardscratchcardmanagementsystem.service;

import com.example.rewardscratchcardmanagementsystem.dto.ClaimResultDto;
import com.example.rewardscratchcardmanagementsystem.entity.CardStatus;
import com.example.rewardscratchcardmanagementsystem.entity.ClaimStatus;
import com.example.rewardscratchcardmanagementsystem.entity.PhoneCard;
import com.example.rewardscratchcardmanagementsystem.entity.RewardClaim;
import com.example.rewardscratchcardmanagementsystem.repository.PhoneCardRepository;
import com.example.rewardscratchcardmanagementsystem.repository.RewardClaimRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClaimService {

    private static final Logger logger = LoggerFactory.getLogger(ClaimService.class);

    private final PhoneCardRepository phoneCardRepository;
    private final RewardClaimRepository rewardClaimRepository;
    private final SpinService spinService;

    private long totalClaims = 0;
    private long successfulClaims = 0;

    public ClaimService(PhoneCardRepository phoneCardRepository,
                        RewardClaimRepository rewardClaimRepository,
                        SpinService spinService) {
        this.phoneCardRepository = phoneCardRepository;
        this.rewardClaimRepository = rewardClaimRepository;
        this.spinService = spinService;
    }

    @Transactional
    public ClaimResultDto claimRewardDTO(String userId) throws Exception {
        totalClaims++; // tăng tổng số lượt claim

        var optionalCard = phoneCardRepository.findFirstAvailableCard(CardStatus.AVAILABLE);

        if (optionalCard.isEmpty()) {
            logger.warn("Không có thẻ cào nào có sẵn. Vui lòng thử lại sau!");
            recordFailedClaim(userId, ClaimStatus.HET_CARD, "Hết thẻ cào");
            return ClaimResultDto.hetTheTrongKho();
        }

        PhoneCard card = optionalCard.get();

        try {
            card.setStatus(CardStatus.CLAIMED);
            phoneCardRepository.save(card);

            RewardClaim claim = new RewardClaim(userId);
            claim.setPhoneCard(card);
            claim.setClaimStatus(ClaimStatus.SUCCESS);
            rewardClaimRepository.save(claim);

            spinService.removeWinCondition(userId);

            successfulClaims++; // tăng số lượt claim thành công
            logger.info("Claim thành công cho user {}. Mã: {}, Giá trị: {}, Nhà mạng: {}",
                    userId, card.getCardCode(), card.getCardValue(), card.getProvider());
            logger.info("Thống kê claims: total = {}, success = {}", totalClaims, successfulClaims);

            return ClaimResultDto.success(card.getCardCode(), card.getCardValue(), card.getProvider());

        } catch (Exception e) {
            recordFailedClaim(userId, ClaimStatus.FAIL, "Lỗi hệ thống: " + e.getMessage());
            logger.error("Claim thất bại cho user {}: {}", userId, e.getMessage());
            throw new Exception("Không thể xử lý yêu cầu claim");
        }
    }

    private void recordFailedClaim(String userId, ClaimStatus status, String errorMessage) {
        RewardClaim claim = new RewardClaim(userId);
        claim.setClaimStatus(status);
        claim.setErrorMessage(errorMessage);
        rewardClaimRepository.save(claim);
    }
}
