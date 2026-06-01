package com.rodolfo.coupon_api.domain.coupon.exception;

public class CouponAlreadyDeletedException extends RuntimeException {
    public CouponAlreadyDeletedException() {
        super("Coupon has already been deleted");
    }
}