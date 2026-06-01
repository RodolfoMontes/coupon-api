package com.rodolfo.coupon_api.domain.coupon;

import com.rodolfo.coupon_api.domain.coupon.exception.CouponAlreadyDeletedException;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Coupon {

    private Long id;
    private String code;
    private String description;
    private BigDecimal discountValue;
    private LocalDate expirationDate;
    private CouponStatus status;
    private boolean published;

    private static final int CODE_LENGTH = 6;

    private Coupon() {
    }

    public static Coupon create(
            String code,
            String description,
            BigDecimal discountValue,
            LocalDate expirationDate,
            boolean published) {

        Coupon coupon = new Coupon();

        coupon.code = normalizeAndValidateCode(code);
        coupon.description = validateDescription(description);
        coupon.discountValue = validateDiscountValue(discountValue);
        coupon.expirationDate = validateExpirationDate(expirationDate);

        coupon.published = published;
        coupon.status = CouponStatus.ACTIVE;

        return coupon;
    }

    private static String normalizeAndValidateCode(String code) {
        if (code == null || code.isBlank()) {
            throw new CouponValidationException("Code is required");
        }

        String normalized = code.replaceAll("[^a-zA-Z0-9]", "");

        if (normalized.length() != CODE_LENGTH) {
            throw new CouponValidationException(
                    "Code must contain exactly 6 alphanumeric characters");
        }


        return normalized.toUpperCase();
    }

    private static String validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new CouponValidationException("Description is required");
        }

        return description;
    }

    private static BigDecimal validateDiscountValue(BigDecimal discountValue) {
        if (discountValue == null) {
            throw new CouponValidationException("Discount value is required");
        }

        if (discountValue.compareTo(new BigDecimal("0.5")) < 0) {
            throw new CouponValidationException(
                    "Discount value must be at least 0.5");
        }

        return discountValue;
    }

    private static LocalDate validateExpirationDate(LocalDate expirationDate) {
        if (expirationDate == null) {
            throw new CouponValidationException("Expiration date is required");
        }

        if (expirationDate.isBefore(LocalDate.now())) {
            throw new CouponValidationException("Expiration date cannot be in the past");
        }

        return expirationDate;
    }

    public void delete() {
        if (this.status == CouponStatus.DELETED) {
            throw new CouponAlreadyDeletedException();
        }
        this.status = CouponStatus.DELETED;
    }

    public static Coupon reconstitute(
            Long id,
            String code,
            String description,
            BigDecimal discountValue,
            LocalDate expirationDate,
            CouponStatus status,
            boolean published) {

        Coupon coupon = new Coupon();
        coupon.id = id;
        coupon.code = code;
        coupon.description = description;
        coupon.discountValue = discountValue;
        coupon.expirationDate = expirationDate;
        coupon.status = status;
        coupon.published = published;

        return coupon;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public CouponStatus getStatus() {
        return status;
    }

    public boolean isPublished() {
        return published;
    }
}