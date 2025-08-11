package com.example.rewardscratchcardmanagementsystem.entity;

public enum SpinResult {
    WIN("Bạn Đã Trúng Thưởng"),
    LOSED("Chúc Bạn May Mắn Lần Sau");

    private final String messageToUser;


    SpinResult(String messageToUser) {
        this.messageToUser = messageToUser;
    }

    public String getMessageToUser() {
        return messageToUser;
    }

}
