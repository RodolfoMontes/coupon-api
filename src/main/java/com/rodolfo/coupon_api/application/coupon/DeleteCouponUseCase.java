package com.rodolfo.coupon_api.application.coupon;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponRepository;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class DeleteCouponUseCase {
    private final CouponRepository repository;

    public DeleteCouponUseCase(CouponRepository repository) {
        this.repository = repository;
    }

    public void execute(long id) {
        Coupon coupon = repository.findById(id)
                .orElseThrow(CouponNotFoundException::new);
        coupon.delete();
        repository.save(coupon);
    }
}
