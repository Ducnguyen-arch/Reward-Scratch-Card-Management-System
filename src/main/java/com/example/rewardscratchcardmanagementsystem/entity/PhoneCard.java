package com.example.rewardscratchcardmanagementsystem.entity;


import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;



//Mỗi thẻ có mã code unique, mệnh giá, nhà mạng và trạng thái thẻ cào

@Entity
@Table(name = "phone_card", indexes = {
        @Index(name = "phone_card_status", columnList = "status"),
        @Index(name = "phone_card_provider", columnList = "provider"),
        @Index(name = "phone_card_provider_status", columnList = "status, provider")
})
public class PhoneCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_cdoe", unique = true, nullable = false, length = 30)
    private String cardCode;

    @Column(name = "card_value", nullable = false)
    private Integer cardValue;

    @Column(name = "provider", nullable = false, length = 30)
    private String provider;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private CardStatus status = CardStatus.AVAILABLE;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;


    public PhoneCard() {

    }

    public PhoneCard(Long id, String cardCode, Integer cardValue, String provider, CardStatus status, LocalDateTime createAt, LocalDateTime updatedAt) {
        this.id = id;
        this.cardCode = cardCode;
        this.cardValue = cardValue;
        this.provider = provider;
        this.status = status;
        this.createAt = createAt;
        this.updatedAt = updatedAt;
    }

    public PhoneCard(String cardCode, Integer cardValue, String provider) {
        this.cardCode = cardCode;
        this.cardValue = cardValue;
        this.provider = provider;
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

    public CardStatus getStatus() {
        return status;
    }

    public void setStatus(CardStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return "PhoneCard{" +
                "id=" + id +
                ", cardCode='" + cardCode + '\'' +
                ", cardValue=" + cardValue +
                ", provider='" + provider + '\'' +
                ", status=" + status +
                ", createAt=" + createAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
