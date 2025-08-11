package com.example.rewardscratchcardmanagementsystem.repository;

import com.example.rewardscratchcardmanagementsystem.entity.SpinHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface SpinRepository extends JpaRepository<SpinHistory, Long>{
    //History user spin theo userid
    Page<SpinHistory>findSpinHistoryBySpinTime(String userId,LocalDateTime localDateTime, Pageable pageable);

    //Delete history to clean db
    void deleteSpinHistoriesBySpinTimeBefore(LocalDateTime localDateTime);

}
