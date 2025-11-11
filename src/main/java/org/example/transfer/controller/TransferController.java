package org.example.transfer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.transfer.dto.TransferRequest;
import org.example.transfer.service.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/transfer")
@Tag(name = "Transfer Controller", description = "DB1 dan ma'lumotlarni qabul qilish va DB2 ga saqlash")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/process")
    @Operation(summary = "Ma'lumotlarni kechiktirib qayta ishlash",
            description = "So'rovni qabul qiladi, 5 soniyadan keyin fonda qayta ishlaydi.")
    @ApiResponse(responseCode = "202", description = "So'rov qabul qilindi va 5 soniyadan keyin qayta ishlanadi",
            content = @Content(schema = @Schema(implementation = Map.class)))
    @ApiResponse(responseCode = "400", description = "Yaroqsiz so'rov (validatsiya xatosi)",
            content = @Content(schema = @Schema(implementation = Map.class)))
    @ApiResponse(responseCode = "500", description = "Ichki server xatoligi",
            content = @Content(schema = @Schema(implementation = Map.class)))
    public ResponseEntity<Map<String, String>> handleRequest(@Valid @RequestBody TransferRequest request) {

        transferService.processAndSaveAfterDelay(request);

        Map<String, String> response = Map.of(
                "message", "So'rov qabul qilindi. 5 soniyadan so'ng DB2 ga saqlanadi."
        );

        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }
}