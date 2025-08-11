package com.example.rewardscratchcardmanagementsystem.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;

//lịch sử quay thưởng

@Entity
@Table(name = "spin_history", indexes = {
        @Index(name = "spin_history_user_id", columnList = "user_id"),
        @Index(name = "spin_history_user_date", columnList = "user_id, spin_time"),
        @Index(name = "spin_history_result", columnList = "result")
})

public class SpinHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false, length = 200)
    private String userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "result", nullable = false, length = 30)
    private SpinResult result;

    @CreationTimestamp
    @Column(name = "spin_time", nullable = false, unique = false)
    private LocalDateTime spinTime;

    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    public SpinHistory() {
    }

    public SpinHistory(String userId, SpinResult result, String ipAddress) {
        this.userId = userId;
        this.result = result;
        this.ipAddress = ipAddress;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public SpinResult getResult() {
        return result;
    }

    public void setResult(SpinResult result) {
        this.result = result;
    }

    public LocalDateTime getSpinTime() {
        return spinTime;
    }

    public void setSpinTime(LocalDateTime spinTime) {
        this.spinTime = spinTime;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SpinHistory that = (SpinHistory) o;
        return id == that.id && Objects.equals(userId, that.userId) && Objects.equals(result, that.result) && Objects.equals(spinTime, that.spinTime) && Objects.equals(ipAddress, that.ipAddress);
    }

    //xác định "bucket" mà obj được lưu trong HashMap, HashSet
    //Search, Insert, delete phần tử trong cấu trúc data
    @Override
    //tính toán hashcode đại diện Object
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "SpinHistory{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", result=" + result +
                ", spinTime=" + spinTime +
                ", ipAddress='" + ipAddress + '\'' +
                '}';
    }
}
