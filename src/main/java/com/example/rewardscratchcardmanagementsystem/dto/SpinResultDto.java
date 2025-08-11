package com.example.rewardscratchcardmanagementsystem.dto;


// Return result whern user spined

import com.example.rewardscratchcardmanagementsystem.entity.SpinResult;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SpinResultDto {

    private SpinResult spinResult;
    private String messageToUser;
    private Integer remainSpin; //Số lần quay còn lại trong ngày của user

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime spinTime;


    public SpinResultDto() {
    }

    public SpinResultDto(SpinResult spinResult, String messageToUser) {
        this.spinResult = spinResult;
        this.messageToUser = messageToUser;
        this.spinTime =LocalDateTime.now();
    }

    public static SpinResultDto win(Integer remainSpin){
        SpinResultDto spinResultDto = new SpinResultDto(SpinResult.WIN, SpinResult.WIN.getMessageToUser());
        spinResultDto.setRemainSpin(remainSpin);
        return spinResultDto;
    }

    public static SpinResultDto lose(Integer remainSpin){
        SpinResultDto spinResultDto = new SpinResultDto(SpinResult.LOSED, SpinResult.LOSED.getMessageToUser());
        spinResultDto.setRemainSpin(remainSpin);
        return spinResultDto;
    }

    public static SpinResultDto Hetluotquay(){
        return new SpinResultDto(SpinResult.LOSED, "Hết lượt quay trong ngày rồi!");
    }


    public SpinResult getSpinResult() {
        return spinResult;
    }

    public void setSpinResult(SpinResult spinResult) {
        this.spinResult = spinResult;
    }

    public String getMessageToUser() {
        return messageToUser;
    }

    public void setMessageToUser(String messageToUser) {
        this.messageToUser = messageToUser;
    }

    public Integer getRemainSpin() {
        return remainSpin;
    }

    public void setRemainSpin(Integer remainSpin) {
        this.remainSpin = remainSpin;
    }

    public LocalDateTime getSpinTime() {
        return spinTime;
    }

    public void setSpinTime(LocalDateTime spinTime) {
        this.spinTime = spinTime;
    }
}
