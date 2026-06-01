package com.rodolfo.coupon_api.infrastructure.web.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
public class CreateCouponRequest {

    @Schema(description = "Coupon code, 6 alphanumeric characters", example = "ABC123")
    @NotBlank(message = "Code is required")
    private String code;

    @Schema(description = "Coupon description", example = "Summer discount")
    @NotBlank(message = "Description is required")
    private String description;

    @Schema(description = "Discount value, minimum 0.5", example = "10.0")
    @NotNull(message = "Discount value is required")
    @DecimalMin(value = "0.5", message = "Discount value must be at least 0.5")
    private BigDecimal discountValue;

    @Schema(description = "Expiration date", example = "2027-01-01")
    @NotNull(message = "Expiration date is required")
    @Future(message = "Expiration date cannot be in the past")
    private LocalDate expirationDate;

    @Schema(description = "Whether the coupon is published", example = "false")
    private boolean published;
}
