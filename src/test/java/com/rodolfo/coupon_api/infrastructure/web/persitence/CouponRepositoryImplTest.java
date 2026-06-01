package com.rodolfo.coupon_api.infrastructure.web.persitence;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponStatus;
import com.rodolfo.coupon_api.infrastructure.mapper.CouponMapper;
import com.rodolfo.coupon_api.infrastructure.persistence.coupon.CouponJpaRepository;
import com.rodolfo.coupon_api.infrastructure.persistence.coupon.CouponRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CouponRepositoryImplTest {

    @Autowired
    private CouponJpaRepository jpaRepository;
    private CouponMapper mapper;
    private CouponRepositoryImpl repository;

    @BeforeEach
    void setup() {
        mapper = new CouponMapper();
        repository = new CouponRepositoryImpl(jpaRepository, mapper);
    }

    @Test
    void shouldSaveCouponAndReturnWithId() {
        Coupon coupon = Coupon.create(
                "ABC123",
                "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        );

        Coupon saved = repository.save(coupon);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCode()).isEqualTo("ABC123");
        assertThat(saved.getStatus()).isEqualTo(CouponStatus.ACTIVE);
    }

    @Test
    void shouldFindCouponById() {
        Coupon coupon = Coupon.create(
                "ABC123",
                "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        );

        Coupon saved = repository.save(coupon);
        Optional<Coupon> found = repository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getCode()).isEqualTo("ABC123");
    }

    @Test
    void shouldReturnEmptyWhenCouponNotFound() {
        Optional<Coupon> found = repository.findById(999L);

        assertThat(found).isEmpty();
    }
}