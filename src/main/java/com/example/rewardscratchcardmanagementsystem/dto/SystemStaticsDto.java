package com.example.rewardscratchcardmanagementsystem.dto;

import java.util.Map;

public class SystemStaticsDto {

    private long totalCardsManage;
    private long availableCardsManage;
    private long claimedCardsManage;
    private Map<String, Long> cardsByProviderManage;
    private Map<Integer, Long> cardsByValueManage;


    private long totalSpinsTodayManage;
    private long totalWinsFollowTime;
    private double winRateTodayFolowTime;

    private long totalClaimsToday;
    private long successfulClaimsToday;
    private long failedClaimsToday;
    private long outOfStockClaimsToday;

    public SystemStaticsDto() {
    }

    public long getTotalCardsManage() {
        return totalCardsManage;
    }

    public void setTotalCardsManage(long totalCardsManage) {
        this.totalCardsManage = totalCardsManage;
    }

    public long getAvailableCardsManage() {
        return availableCardsManage;
    }

    public void setAvailableCardsManage(long availableCardsManage) {
        this.availableCardsManage = availableCardsManage;
    }

    public long getClaimedCardsManage() {
        return claimedCardsManage;
    }

    public void setClaimedCardsManage(long claimedCardsManage) {
        this.claimedCardsManage = claimedCardsManage;
    }

    public Map<String, Long> getCardsByProviderManage() {
        return cardsByProviderManage;
    }

    public void setCardsByProviderManage(Map<String, Long> cardsByProviderManage) {
        this.cardsByProviderManage = cardsByProviderManage;
    }

    public Map<Integer, Long> getCardsByValueManage() {
        return cardsByValueManage;
    }

    public void setCardsByValueManage(Map<Integer, Long> cardsByValueManage) {
        this.cardsByValueManage = cardsByValueManage;
    }

    public long getTotalSpinsTodayManage() {
        return totalSpinsTodayManage;
    }

    public void setTotalSpinsTodayManage(long totalSpinsTodayManage) {
        this.totalSpinsTodayManage = totalSpinsTodayManage;
    }

    public long getTotalWinsFollowTime() {
        return totalWinsFollowTime;
    }

    public void setTotalWinsFollowTime(long totalWinsFollowTime) {
        this.totalWinsFollowTime = totalWinsFollowTime;
    }

    public double getWinRateTodayFolowTime() {
        return winRateTodayFolowTime;
    }

    public void setWinRateTodayFolowTime(double winRateTodayFolowTime) {
        this.winRateTodayFolowTime = winRateTodayFolowTime;
    }

    public long getTotalClaimsToday() {
        return totalClaimsToday;
    }

    public void setTotalClaimsToday(long totalClaimsToday) {
        this.totalClaimsToday = totalClaimsToday;
    }

    public long getSuccessfulClaimsToday() {
        return successfulClaimsToday;
    }

    public void setSuccessfulClaimsToday(long successfulClaimsToday) {
        this.successfulClaimsToday = successfulClaimsToday;
    }

    public long getFailedClaimsToday() {
        return failedClaimsToday;
    }

    public void setFailedClaimsToday(long failedClaimsToday) {
        this.failedClaimsToday = failedClaimsToday;
    }

    public long getOutOfStockClaimsToday() {
        return outOfStockClaimsToday;
    }

    public void setOutOfStockClaimsToday(long outOfStockClaimsToday) {
        this.outOfStockClaimsToday = outOfStockClaimsToday;
    }
}
