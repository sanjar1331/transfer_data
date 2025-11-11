package org.example.transfer.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TransferRequest {

    @NotBlank(message = "username bo'sh bo'lmasligi kerak")
    @Schema(description = "Foydalanuvchi nomi", example = "db1_user")
    private String username;

    @NotBlank(message = "rawPassword bo'sh bo'lmasligi kerak")
    @Size(min = 8, message = "Parol kamida 8 belgidan iborat bo'lishi kerak")
    @Schema(description = "Shifrlanmagan parol", example = "MySecret123!")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String rawPassword;

    @Schema(description = "DB1 dan kelgan qo'shimcha ma'lumot", example = "Source data payload")
    private String sourceData;
}