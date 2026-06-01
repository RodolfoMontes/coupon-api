package com.rodolfo.coupon_api.application.coupon;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateCouponUseCaseTest {

    @Mock
    private CouponRepository repository;

    @InjectMocks
    private CreateCouponUseCase useCase;

    @Test
    void shouldCreateCouponSuccessfully() {
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        Coupon coupon = useCase.execute(
                "ABC123",
                "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        );

        assertThat(coupon.getCode()).isEqualTo("ABC123");
        assertThat(coupon.getDiscountValue()).isEqualByComparingTo("10.0");
    }
}