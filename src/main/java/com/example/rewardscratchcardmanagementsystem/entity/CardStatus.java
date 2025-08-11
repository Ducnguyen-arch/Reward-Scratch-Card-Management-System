package com.example.rewardscratchcardmanagementsystem.entity;

public enum CardStatus {
    AVAILABLE("Có sẵn card"),
    CLAIMED("Đã sử dụng"),
    EXPIRED("Hết hạn");

    private final String descript;

    CardStatus(String descript) {
        this.descript = descript;
    }

    public String getDescript() {
        return descript;
    }
}
