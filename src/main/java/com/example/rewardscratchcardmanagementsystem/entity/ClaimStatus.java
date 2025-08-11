package com.example.rewardscratchcardmanagementsystem.entity;

public enum ClaimStatus {
    PENDING("Đang chờ xử lý"),
    SUCCESS("Yêu cầu thành công"),
    FAIL("Thất bại"),
    HET_CARD("Hết card");

    private final String descript;


    ClaimStatus(String descript) {
        this.descript = descript;
    }

    public String getDescript() {
        return descript;
    }
}
