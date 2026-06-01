package com.rodolfo.coupon_api.domain.coupon;

import com.rodolfo.coupon_api.domain.coupon.exception.CouponAlreadyDeletedException;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CouponTest {

    @Test
    void shouldCreateCouponSuccessfully() {
        Coupon coupon = Coupon.create(
                "ABC123",
                "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        );

        assertThat(coupon.getCode()).isEqualTo("ABC123");
        assertThat(coupon.getStatus()).isEqualTo(CouponStatus.ACTIVE);
        assertThat(coupon.isPublished()).isFalse();
    }

    @Test
    void shouldRemoveSpecialCharactersFromCode() {
        Coupon coupon = Coupon.create(
                "AB@C1#23",
                "Desconto",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        );

        assertThat(coupon.getCode()).isEqualTo("ABC123");
    }

    @Test
    void shouldThrowExceptionWhenCodeIsNull() {
        assertThatThrownBy(() -> Coupon.create(
                null,
                "Desconto",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        ))
                .isInstanceOf(CouponValidationException.class)
                .hasMessage("Code is required");
    }

    @Test
    void shouldThrowExceptionWhenCodeHasLessThan6Chars() {
        assertThatThrownBy(() -> Coupon.create(
                "AB@C",
                "Desconto",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        ))
                .isInstanceOf(CouponValidationException.class)
                .hasMessage("Code must contain exactly 6 alphanumeric characters");
    }

    @Test
    void shouldThrowExceptionWhenDiscountValueIsLessThanMinimum() {
        assertThatThrownBy(() -> Coupon.create(
                "ABC123",
                "Desconto",
                new BigDecimal("0.4"),
                LocalDate.now().plusDays(10),
                false
        ))
                .isInstanceOf(CouponValidationException.class)
                .hasMessage("Discount value must be at least 0.5");
    }

    @Test
    void shouldThrowExceptionWhenDiscountValueIsNull() {
        assertThatThrownBy(() -> Coupon.create(
                "ABC123",
                "Desconto",
                null,
                LocalDate.now().plusDays(10),
                false
        ))
                .isInstanceOf(CouponValidationException.class)
                .hasMessage("Discount value is required");
    }

    @Test
    void shouldThrowExceptionWhenExpirationDateIsInThePast() {
        assertThatThrownBy(() -> Coupon.create(
                "ABC123",
                "Desconto",
                new BigDecimal("10.0"),
                LocalDate.now().minusDays(1),
                false
        ))
                .isInstanceOf(CouponValidationException.class)
                .hasMessage("Expiration date cannot be in the past");
    }

    @Test
    void shouldThrowExceptionWhenExpirationDateIsNull() {
        assertThatThrownBy(() -> Coupon.create(
                "ABC123",
                "Desconto",
                new BigDecimal("10.0"),
                null,
                false
        ))
                .isInstanceOf(CouponValidationException.class)
                .hasMessage("Expiration date is required");
    }

    @Test
    void shouldDeleteCouponSuccessfully() {
        Coupon coupon = Coupon.create(
                "ABC123",
                "Desconto",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        );

        coupon.delete();

        assertThat(coupon.getStatus()).isEqualTo(CouponStatus.DELETED);
    }

    @Test
    void shouldThrowExceptionWhenDeletingAlreadyDeletedCoupon() {
        Coupon coupon = Coupon.create(
                "ABC123",
                "Desconto",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                false
        );

        coupon.delete();

        assertThatThrownBy(() -> coupon.delete())
                .isInstanceOf(CouponAlreadyDeletedException.class)
                .hasMessage("Coupon has already been deleted");
    }

    @Test
    void shouldCreateCouponAsPublished() {
        Coupon coupon = Coupon.create(
                "ABC123",
                "Desconto",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                true
        );

        assertThat(coupon.isPublished()).isTrue();
    }
}