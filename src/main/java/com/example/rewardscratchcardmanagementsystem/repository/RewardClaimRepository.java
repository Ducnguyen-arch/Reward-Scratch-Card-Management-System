package com.example.rewardscratchcardmanagementsystem.repository;

import com.example.rewardscratchcardmanagementsystem.entity.ClaimStatus;
import com.example.rewardscratchcardmanagementsystem.entity.RewardClaim;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RewardClaimRepository extends JpaRepository<RewardClaim, Long> {
    //find user claimed
    Optional<RewardClaim>findFirstByUserIdAndClaimStatusOrderByClaimTimeDesc(String userId, ClaimStatus claimStatus);

    //history user claimed by userId
    Page<RewardClaim> findByUserIdOrderByClaimTimeDesc(String userId, Pageable pageable);

    //history user claimed by status
    Page<RewardClaim> findByClaimStatusOrderByClaimTimeDesc(ClaimStatus claimStatus, Pageable pageable);


}
