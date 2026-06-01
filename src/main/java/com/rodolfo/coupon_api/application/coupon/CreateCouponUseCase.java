package com.rodolfo.coupon_api.application.coupon;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class CreateCouponUseCase {
    private final CouponRepository repository;

    public CreateCouponUseCase(CouponRepository repository) {
        this.repository = repository;
    }

    public Coupon execute(
            String code,
            String description,
            BigDecimal discountValue,
            LocalDate expirationDate,
            boolean published) {
        Coupon coupon = Coupon.create(code, description, discountValue, expirationDate, published);
        return repository.save(coupon);
    }
}
