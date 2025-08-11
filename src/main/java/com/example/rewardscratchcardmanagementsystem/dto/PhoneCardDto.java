package com.example.rewardscratchcardmanagementsystem.dto;

import com.example.rewardscratchcardmanagementsystem.entity.CardStatus;
import com.example.rewardscratchcardmanagementsystem.entity.PhoneCard;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class PhoneCardDto {
    private Long id;
    private String cardCode;
    private int cardValue;
    private String provider;
    private CardStatus cardStatus;


    @JsonFormat (pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;


    public PhoneCardDto() {
    }

    public PhoneCardDto(Long id, String cardCode, int cardValue, String provider, CardStatus cardStatus, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.cardCode = cardCode;
        this.cardValue = cardValue;
        this.provider = provider;
        this.cardStatus = cardStatus;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public PhoneCardDto(PhoneCard phoneCard) {
        this.id = phoneCard.getId();
        this.cardCode = phoneCard.getCardCode();
        this.cardValue = phoneCard.getCardValue();
        this.provider = phoneCard.getProvider();
        this.cardStatus = phoneCard.getStatus();
        this.createdAt = phoneCard.getCreateAt();
        this.updatedAt = phoneCard.getUpdatedAt();
    }

    //Security for scratch Card >> Just show *** for first character and end character
    private String SecureCardCode(String cardCode){
        if(cardCode == null || cardCode.length() < 8){
            return cardCode;
        }else{
            String firstCharacter = cardCode.substring(0,3);
            String endCharacter = cardCode.substring(cardCode.length() - 3);
            return firstCharacter + "***" + endCharacter;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardCode() {
        return cardCode;
    }

    public void setCardCode(String cardCode) {
        this.cardCode = cardCode;
    }

    public int getCardValue() {
        return cardValue;
    }

    public void setCardValue(int cardValue) {
        this.cardValue = cardValue;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public CardStatus getCardStatus() {
        return cardStatus;
    }

    public void setCardStatus(CardStatus cardStatus) {
        this.cardStatus = cardStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
