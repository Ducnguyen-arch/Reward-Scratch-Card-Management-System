package com.example.rewardscratchcardmanagementsystem.entity;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_spin")
public class UserSpin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    @Column(name = "date")
    private LocalDateTime localDateTime;

    private int spinsToday;

    private boolean canClaim;

    public UserSpin() {}

    public UserSpin(String userId, LocalDateTime localDateTime) {
        this.userId = userId;
        this.localDateTime = localDateTime;
        this.spinsToday = 0;
        this.canClaim = false;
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

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public int getSpinsToday() {
        return spinsToday;
    }

    public void setSpinsToday(int spinsToday) {
        this.spinsToday = spinsToday;
    }

    public boolean isCanClaim() {
        return canClaim;
    }

    public void setCanClaim(boolean canClaim) {
        this.canClaim = canClaim;
    }
}
