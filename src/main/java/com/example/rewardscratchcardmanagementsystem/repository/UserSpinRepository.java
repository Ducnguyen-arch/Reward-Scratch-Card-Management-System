package com.example.rewardscratchcardmanagementsystem.repository;


import com.example.rewardscratchcardmanagementsystem.entity.UserSpin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.Optional;

public interface UserSpinRepository extends JpaRepository<UserSpin, Long> {

    // If your field is actually called 'spinDate'
    Optional<UserSpin> findByUserIdAndLocalDateTime(String userId, LocalDateTime localDateTime);

}
