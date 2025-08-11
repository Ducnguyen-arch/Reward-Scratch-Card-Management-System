package com.example.rewardscratchcardmanagementsystem.dto;


//Thông tin Scratch Card trong kho

import com.example.rewardscratchcardmanagementsystem.entity.ClaimStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.cglib.core.Local;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClaimResultDto {
    private ClaimStatus claimStatus;
    private String claimMessage;

    private String cardCode;
    private Integer cardValue;
    private String provider;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    public LocalDateTime claimTime;

    public ClaimResultDto() {
    }

    public ClaimResultDto(ClaimStatus claimStatus, String claimMessage) {
        this.claimStatus = claimStatus;
        this.claimMessage = claimMessage;
        this.claimTime = LocalDateTime.now();
    }


    public static ClaimResultDto success(String cardCode, Integer cardValue, String provider ){
        ClaimResultDto claimResultDto = new ClaimResultDto(ClaimStatus.SUCCESS, "Chúc mừng bạn nhận thẻ cào!" );
        claimResultDto.setCardCode(cardCode);
        claimResultDto.setCardValue(cardValue);
        claimResultDto.setProvider(provider);
        return claimResultDto;
    }

    public static ClaimResultDto hetTheTrongKho(){
        return new ClaimResultDto(ClaimStatus.HET_CARD, "Hết thẻ cào. Vui lòng thử lại sau!");
    }

    public static ClaimResultDto failure(String errorMessage){
        return new ClaimResultDto(ClaimStatus.FAIL,errorMessage);
    }

    public static ClaimResultDto userClaimed(String errorMessage){
        return new ClaimResultDto(ClaimStatus.FAIL,"Bạn đã nhận thưởng rồi");
    }

    public ClaimStatus getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(ClaimStatus claimStatus) {
        this.claimStatus = claimStatus;
    }

    public String getClaimMessage() {
        return claimMessage;
    }

    public void setClaimMessage(String claimMessage) {
        this.claimMessage = claimMessage;
    }

    public String getCardCode() {
        return cardCode;
    }

    public void setCardCode(String cardCode) {
        this.cardCode = cardCode;
    }

    public Integer getCardValue() {
        return cardValue;
    }

    public void setCardValue(Integer cardValue) {
        this.cardValue = cardValue;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public LocalDateTime getClaimTime() {
        return claimTime;
    }

    public void setClaimTime(LocalDateTime claimTime) {
        this.claimTime = claimTime;
    }
}
