package com.rodolfo.coupon_api.application.coupon;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponRepository;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class FindCouponUseCase {
    private final CouponRepository repository;

    public FindCouponUseCase(CouponRepository repository) {
        this.repository = repository;
    }

    public Coupon execute(long id) {
        return repository.findById(id)
                .orElseThrow(CouponNotFoundException::new);
    }
}
