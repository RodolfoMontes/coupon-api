package com.rodolfo.coupon_api.infrastructure.web.response;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
public class CouponResponse {

    private final Long id;
    private final String code;
    private final String description;
    private final BigDecimal discountValue;
    private final LocalDate expirationDate;
    private final CouponStatus status;
    private final boolean published;

    private CouponResponse(Coupon coupon) {
        this.id = coupon.getId();
        this.code = coupon.getCode();
        this.description = coupon.getDescription();
        this.discountValue = coupon.getDiscountValue();
        this.expirationDate = coupon.getExpirationDate();
        this.status = coupon.getStatus();
        this.published = coupon.isPublished();
    }

    public static CouponResponse from(Coupon coupon) {
        return new CouponResponse(coupon);
    }
}