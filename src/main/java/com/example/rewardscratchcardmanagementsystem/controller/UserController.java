package com.example.rewardscratchcardmanagementsystem.controller;

import com.example.rewardscratchcardmanagementsystem.dto.ClaimResultDto;
import com.example.rewardscratchcardmanagementsystem.dto.SpinResultDto;
import com.example.rewardscratchcardmanagementsystem.service.CardService;
import com.example.rewardscratchcardmanagementsystem.service.ClaimService;
import com.example.rewardscratchcardmanagementsystem.service.SpinService;
import com.example.rewardscratchcardmanagementsystem.until.ValidationUtil;
import io.micrometer.core.annotation.Timed;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")

public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final CardService cardService;
    private final ClaimService claimService;
    private final SpinService spinService;


    public UserController(CardService cardService, ClaimService claimService, SpinService spinService) {
        this.cardService = cardService;
        this.claimService = claimService;
        this.spinService = spinService;
    }

     // API spin scratch card
     // User spin for reward card or not
    @PostMapping("/spin")
    @Timed(value = "user_spin" , description = "User spin during time ran")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200" , description = "Quay thưởng success! Good luck baby"),
            @ApiResponse(responseCode = "400" , description = "Lỗi data"),
            @ApiResponse(responseCode = "401" , description = "Quay quá lần cho phép! ")
    })
    public ResponseEntity<SpinResultDto> spinResultDtoResponseEntity(
            @Parameter(description = "user id", required = true)
            @RequestHeader("User_Id") String userId,
            HttpServletRequest request) throws IllegalAccessException {

        //Validation User ID
        if (!ValidationUtil.isValidUserId(userId)){
            throw new IllegalAccessException("User id không hợp lệ");
        }
        String addressIPUser = getUserIpRequest(request);
        SpinResultDto spinResultDto = spinService.spinResultDto(userId, addressIPUser);
        return ResponseEntity.ok(spinResultDto);
    }

    // API user claims thẻ cào khi trúng thưởng
    @PostMapping("/claim-card")
    @Timed(value = "user_claim" , description = "User claim during time ran")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Claim thành công"),
            @ApiResponse(responseCode = "400", description = "User không đủ điều kiện để claim nhận thưởng"),
            @ApiResponse(responseCode = "402", description = "Hết thẻ cào")
    })
    public ResponseEntity<ClaimResultDto> claimRewardbyUser(
            @Parameter(description = "user id", required = true)
            @RequestHeader("User_Id") String userId) throws Exception {
        logger.info("User is attempting to claim reward {}", userId );

        // Validate user ID
        if (!ValidationUtil.isValidUserId(userId)) {
            throw new IllegalArgumentException("User ID invalid");
        }
        // Execute claim
        ClaimResultDto claimResultDto = claimService.claimRewardDTO(userId);

        return ResponseEntity.ok(claimResultDto);
    }

    // API check trạng thái user có thể quay thưởng không
    @GetMapping("/spin-status-user")
    public ResponseEntity<SpinStatusDto> getSpinStatus(
            @Parameter(description = "User ID", required = true)
            @RequestHeader("User_Id") String userId) {

        if (!ValidationUtil.isValidUserId(userId)) {
            throw new IllegalArgumentException("User ID không hợp lệ");
        }
        int remainSpins = spinService.getRemainSpins(userId);
        boolean isUserCanClaim = spinService.isConditionKeyToClaim(userId);

        SpinStatusDto status = new SpinStatusDto();
        status.setRemainingSpins(remainSpins);
        status.setCanClaim(isUserCanClaim);
        status.setCanSpin(remainSpins > 0);

        return ResponseEntity.ok(status);
    }

    public static class SpinStatusDto {
        private int remainSpins;
        private boolean isUserCanSpin;
        private boolean isUserCanClaim;

        public int getRemainingSpins() { return remainSpins; }
        public void setRemainingSpins(int remainingSpins) { this.remainSpins = remainingSpins; }

        public boolean isCanSpin() { return isUserCanSpin; }
        public void setCanSpin(boolean canSpin) { this.isUserCanSpin = canSpin; }

        public boolean isCanClaim() { return isUserCanClaim; }
        public void setCanClaim(boolean canClaim) { this.isUserCanClaim = canClaim; }
    }
    private String getUserIpRequest(HttpServletRequest request) {
        return null;
    }

}
