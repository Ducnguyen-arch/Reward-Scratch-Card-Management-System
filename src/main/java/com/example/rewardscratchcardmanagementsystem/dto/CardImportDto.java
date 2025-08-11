package com.example.rewardscratchcardmanagementsystem.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//thông tin khi import card từ file csv vào db
public class CardImportDto {
    private int totalCardRecords;
    private int totalCardSuccess;
    private int totalCardFail;
    private int totalCardDuplicate;
    private List<String> errorMessage = new ArrayList<>();
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timeToImportFile;

    public CardImportDto() {
        this.timeToImportFile = LocalDateTime.now();
    }
    // Convenience methods
    public void addError(String error) {
        this.errorMessage.add(error);
    }

    public boolean hasErrors() {
        return !errorMessage.isEmpty();
    }

    public boolean isSuccessful() {
        return totalCardFail == 0 && totalCardSuccess > 0;
    }

    public int getTotalCardRecords() {
        return totalCardRecords;
    }

    public void setTotalCardRecords(int totalCardRecords) {
        this.totalCardRecords = totalCardRecords;
    }

    public int getTotalCardSuccess() {
        return totalCardSuccess;
    }

    public void setTotalCardSuccess(int totalCardSuccess) {
        this.totalCardSuccess = totalCardSuccess;
    }

    public int getTotalCardFail() {
        return totalCardFail;
    }

    public void setTotalCardFail(int totalCardFail) {
        this.totalCardFail = totalCardFail;
    }

    public int getTotalCardDuplicate() {
        return totalCardDuplicate;
    }

    public void setTotalCardDuplicate(int totalCardDuplicate) {
        this.totalCardDuplicate = totalCardDuplicate;
    }

    public List<String> getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(List<String> errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getTimeToImportFile() {
        return timeToImportFile;
    }

    public void setTimeToImportFile(LocalDateTime timeToImportFile) {
        this.timeToImportFile = timeToImportFile;
    }
}
