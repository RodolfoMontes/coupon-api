package com.rodolfo.coupon_api.infrastructure.persistence.coupon;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponRepository;
import com.rodolfo.coupon_api.infrastructure.mapper.CouponMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CouponRepositoryImpl implements CouponRepository {

    private final CouponJpaRepository jpaRepository;
    private final CouponMapper mapper;

    public CouponRepositoryImpl(CouponJpaRepository jpaRepository, CouponMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Coupon save(Coupon coupon) {
        CouponEntity entity = mapper.toEntity(coupon);
        CouponEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Coupon> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
}