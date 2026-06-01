package com.rodolfo.coupon_api.application.coupon;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponRepository;
import com.rodolfo.coupon_api.domain.coupon.CouponStatus;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FindCouponUseCaseTest {

    @Mock
    private CouponRepository repository;

    @InjectMocks
    private FindCouponUseCase useCase;

    @Test
    void shouldFindCouponSuccessfully() {
        Coupon coupon = Coupon.reconstitute(
                1L,
                "ABC123",
                "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                CouponStatus.ACTIVE,
                false
        );

        when(repository.findById(1L)).thenReturn(Optional.of(coupon));

        Coupon found = useCase.execute(1L);

        assertThat(found.getId()).isEqualTo(1L);
        assertThat(found.getCode()).isEqualTo("ABC123");
    }

    @Test
    void shouldThrowExceptionWhenCouponNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(1L))
                .isInstanceOf(CouponNotFoundException.class)
                .hasMessage("Coupon not found");
    }
}