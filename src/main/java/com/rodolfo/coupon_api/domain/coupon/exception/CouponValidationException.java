package com.rodolfo.coupon_api.domain.coupon.exception;

public class CouponValidationException extends RuntimeException {
    public CouponValidationException(String message) {
        super(message);
    }
}