package com.example.rewardscratchcardmanagementsystem.service;

import com.example.rewardscratchcardmanagementsystem.dto.CardImportDto;
import com.example.rewardscratchcardmanagementsystem.entity.PhoneCard;
import com.example.rewardscratchcardmanagementsystem.repository.PhoneCardRepository;
import com.example.rewardscratchcardmanagementsystem.repository.RewardClaimRepository;
import com.example.rewardscratchcardmanagementsystem.repository.SpinRepository;
import com.opencsv.bean.CsvToBeanBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CardService {

    private static final Logger logger = LoggerFactory.getLogger(CardService.class);

    private final PhoneCardRepository phoneCardRepository;
    private final SpinRepository spinRepository;
    private final RewardClaimRepository rewardClaimRepository;

    @Value("#{'${reward-scratch-card-management-system.import.allowed-providers}'.split(',')}")
    private List<String> allowedProviders;

    @Value("#{'${reward-scratch-card-management-system.import.allowed-values}'.split(',')}")
    private List<Integer> allowedValues;

    @Value("${reward-scratch-card-management-system.import.max-batch-size:20000}")
    private int maxBatchSize;

    public CardService(PhoneCardRepository phoneCardRepository,
                       SpinRepository spinRepository,
                       RewardClaimRepository rewardClaimRepository) {
        this.phoneCardRepository = phoneCardRepository;
        this.spinRepository = spinRepository;
        this.rewardClaimRepository = rewardClaimRepository;
    }

     //Import thẻ cào từ CSV
    @Transactional
    public CardImportDto importCardsFromCSVFile(MultipartFile csvFile) {
        logger.info("Bắt đầu import file: {} (size: {} bytes)",
                csvFile.getOriginalFilename(), csvFile.getSize());

        CardImportDto result = new CardImportDto();

        try {
            List<CsvCardRecord> csvCardRecords = new CsvToBeanBuilder<CsvCardRecord>(
                    new InputStreamReader(csvFile.getInputStream()))
                    .withType(CsvCardRecord.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build()
                    .parse();

            result.setTotalCardRecords(csvCardRecords.size());

            if (csvCardRecords.size() > maxBatchSize) {
                throw new RuntimeException("Số lượng bản ghi vượt quá giới hạn: " + maxBatchSize + "Mb");
            }

            List<PhoneCard> validCards = new ArrayList<>();
            Set<String> duplicateInFile = new HashSet<>();

            // Lấy cardCode từ file
            List<String> cardCodesFromFile = csvCardRecords.stream()
                    .map(CsvCardRecord::getCardCode)
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .collect(Collectors.toList());

            // Lấy cardCode đã tồn tại trong DB
            Set<String> existingCodes = phoneCardRepository.findAllByCardCodeIn(cardCodesFromFile);

            for (CsvCardRecord record : csvCardRecords) {
                boolean isValid = true;

                try {
                    validateCardRecord(record);

                    if (duplicateInFile.contains(record.getCardCode())) {
                        result.addError("Duplicate trong file: " + record.getCardCode());
                        result.setTotalCardFail(result.getTotalCardFail() + 1);
                        isValid = false;
                    }

                    if (existingCodes.contains(record.getCardCode())) {
                        result.addError("Card code đã tồn tại: " + record.getCardCode());
                        result.setTotalCardDuplicate(result.getTotalCardDuplicate() + 1);
                        isValid = false;
                    }

                    if (isValid) {
                        validCards.add(new PhoneCard(
                                record.getCardCode().trim(),
                                record.getCardValue(),
                                record.getProvider().trim()
                        ));
                        duplicateInFile.add(record.getCardCode());
                    }

                } catch (Exception e) {
                    result.addError("Lỗi record " + record.getCardCode() + ": " + e.getMessage());
                    result.setTotalCardFail(result.getTotalCardFail() + 1);
                }
            }

            if (!validCards.isEmpty()) {
                phoneCardRepository.saveAll(validCards);
                result.setTotalCardSuccess(validCards.size());
                logger.info("Đã import {} thẻ thành công", validCards.size());
            }

        } catch (Exception e) {
            logger.error("Lỗi import phone cards", e);
            result.addError("Import thất bại: " + e.getMessage());
        }

        return result;
    }

    // Valid data từng line trong file csv ( từng record)

    private void validateCardRecord(CsvCardRecord record) {
        if (record.getCardCode() == null || record.getCardCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Card code không được để trống");
        }

        if (record.getCardValue() == null || record.getCardValue() <= 0) {
            throw new IllegalArgumentException("Card value phải lớn hơn 0");
        }

        if (!allowedValues.contains(record.getCardValue())) {
            throw new IllegalArgumentException("Card value không hợp lệ: " + record.getCardValue());
        }

        if (record.getProvider() == null || record.getProvider().trim().isEmpty()) {
            throw new IllegalArgumentException("Provider không được để trống");
        }

        if (!allowedProviders.contains(record.getProvider().trim())) {
            throw new IllegalArgumentException("Provider không hợp lệ: " + record.getProvider());
        }
    }

    public static class CsvCardRecord {
        private String cardCode;
        private Integer cardValue;
        private String provider;

        public String getCardCode() { return cardCode; }
        public void setCardCode(String cardCode) { this.cardCode = cardCode; }

        public Integer getCardValue() { return cardValue; }
        public void setCardValue(Integer cardValue) { this.cardValue = cardValue; }

        public String getProvider() { return provider; }
        public void setProvider(String provider) { this.provider = provider; }
    }
}
