package com.example.rewardscratchcardmanagementsystem.entity;


//lưu trữ phần thưởng
//khi user trúng thưởng >>> yêu cầu thẻ cào (claim)

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "reward_claim", indexes = {
        @Index(name = "reward_claim_user_id", columnList = "user_id"),
        @Index(name = "reward_claim_status", columnList = "status"),
        @Index(name = "reward_claim_card_id", columnList = "phone_card_id")

})

public class RewardClaim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id" , nullable = false , length = 200)
    private String userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "phone_card_id", nullable = false)
    private PhoneCard phoneCard;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private ClaimStatus claimStatus = ClaimStatus.PENDING;


    @CreationTimestamp
    @Column(name = "claim_time", nullable = false, updatable = false)
    private LocalDateTime claimTime;

    @Column(name = "error_message", length = 400)
    private String errorMessage;

    public RewardClaim() {
    }

    public RewardClaim(String userId) {
        this.userId = userId;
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

    public PhoneCard getPhoneCard() {
        return phoneCard;
    }

    public void setPhoneCard(PhoneCard phoneCard) {
        this.phoneCard = phoneCard;
    }

    public ClaimStatus getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(ClaimStatus claimStatus) {
        this.claimStatus = claimStatus;
    }

    public LocalDateTime getClaimTime() {
        return claimTime;
    }

    public void setClaimTime(LocalDateTime claimTime) {
        this.claimTime = claimTime;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RewardClaim that = (RewardClaim) o;
        return Objects.equals(id, that.id) && Objects.equals(userId, that.userId) && Objects.equals(phoneCard, that.phoneCard) && claimStatus == that.claimStatus && Objects.equals(claimTime, that.claimTime) && Objects.equals(errorMessage, that.errorMessage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
