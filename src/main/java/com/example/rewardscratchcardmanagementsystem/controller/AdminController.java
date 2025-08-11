package com.example.rewardscratchcardmanagementsystem.controller;

import com.example.rewardscratchcardmanagementsystem.dto.CardImportDto;
import com.example.rewardscratchcardmanagementsystem.service.CardService;
import com.example.rewardscratchcardmanagementsystem.until.ValidationUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * API cho admin
 * import thẻ cào, quản lý thẻ
 */
@RestController
@RequestMapping("/admin")
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);
    private final CardService cardService;

    public AdminController(CardService cardService) {
        this.cardService = cardService;
    }

    //API import thẻ cào từ CSV file
    @PostMapping(value = "/cards/import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Import file thành công"),
            @ApiResponse(responseCode = "400", description = "File không hợp lệ. Kiểm tra lại!"),
            @ApiResponse(responseCode = "469", description = "File quá lớn, vượt MB cho phép")
    })
    public ResponseEntity<CardImportDto> importCards(
            @Parameter(description = "File CSV chứa thẻ cào", required = true)
            @RequestPart("file") MultipartFile csvFile,

            @Parameter(description = "Admin user ID", required = true)
            @RequestHeader("Admin_Id") String adminId) {

        logger.info("Admin {} đang import thẻ cào từ file: {}", adminId, csvFile.getOriginalFilename());

        // Validate admin ID
        if (!ValidationUtil.isValidUserId(adminId)) {
            throw new IllegalArgumentException("Admin ID không hợp lệ");
        }
        // Import file
        CardImportDto cardImportDto = cardService.importCardsFromCSVFile(csvFile);

        logger.info("Import file thành công từ admin {}: {} success, {} failed",
                adminId, cardImportDto.getTotalCardSuccess(), cardImportDto.getTotalCardFail());
        return ResponseEntity.ok(cardImportDto);
    }

    //API xóa cache
//    @PostMapping("/cache/clear")
//    public ResponseEntity<String> clearCache(
//            @RequestHeader("Admin_Id") String adminId) {
//
//        logger.warn("Admin {} xóa system cache", adminId);
//
////        cardService.clearPhoneCardCache();
//        return ResponseEntity.ok("Cache đã được xóa thành công");
//    }

}