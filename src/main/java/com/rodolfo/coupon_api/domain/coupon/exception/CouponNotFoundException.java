package com.rodolfo.coupon_api.domain.coupon.exception;

public class CouponNotFoundException extends RuntimeException {
    public CouponNotFoundException() {
        super("Coupon not found");
    }
}