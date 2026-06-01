package com.rodolfo.coupon_api.application.coupon;

import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponRepository;
import com.rodolfo.coupon_api.domain.coupon.CouponStatus;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponAlreadyDeletedException;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteCouponUseCaseTest {

    @Mock
    private CouponRepository repository;

    @InjectMocks
    private DeleteCouponUseCase useCase;

    @Test
    void shouldDeleteCouponSuccessfully() {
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
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        useCase.execute(1L);

        verify(repository, times(1)).save(coupon);
    }

    @Test
    void shouldThrowExceptionWhenCouponNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(1L))
                .isInstanceOf(CouponNotFoundException.class)
                .hasMessage("Coupon not found");
    }

    @Test
    void shouldThrowExceptionWhenCouponAlreadyDeleted() {
        Coupon coupon = Coupon.reconstitute(
                1L,
                "ABC123",
                "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                CouponStatus.DELETED,
                false
        );

        when(repository.findById(1L)).thenReturn(Optional.of(coupon));

        assertThatThrownBy(() -> useCase.execute(1L))
                .isInstanceOf(CouponAlreadyDeletedException.class)
                .hasMessage("Coupon has already been deleted");
    }
}