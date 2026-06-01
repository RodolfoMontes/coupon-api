package com.rodolfo.coupon_api.infrastructure.web.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.rodolfo.coupon_api.application.coupon.CreateCouponUseCase;
import com.rodolfo.coupon_api.application.coupon.DeleteCouponUseCase;
import com.rodolfo.coupon_api.application.coupon.FindCouponUseCase;
import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.domain.coupon.CouponStatus;
import com.rodolfo.coupon_api.domain.coupon.exception.CouponNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CouponControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    @MockitoBean
    private CreateCouponUseCase createCouponUseCase;

    @MockitoBean
    private FindCouponUseCase findCouponUseCase;

    @MockitoBean
    private DeleteCouponUseCase deleteCouponUseCase;

    @Test
    void shouldCreateCouponAndReturn201() throws Exception {
        Coupon coupon = Coupon.reconstitute(
                1L, "ABC123", "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                CouponStatus.ACTIVE, false
        );

        when(createCouponUseCase.execute(any(), any(), any(), any(), anyBoolean()))
                .thenReturn(coupon);

        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "code", "ABC123",
                                "description", "Desconto de verão",
                                "discountValue", 10.0,
                                "expirationDate", LocalDate.now().plusDays(10).toString(),
                                "published", false
                        ))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("ABC123"));
    }

    @Test
    void shouldFindCouponAndReturn200() throws Exception {
        Coupon coupon = Coupon.reconstitute(
                1L, "ABC123", "Desconto de verão",
                new BigDecimal("10.0"),
                LocalDate.now().plusDays(10),
                CouponStatus.ACTIVE, false
        );

        when(findCouponUseCase.execute(1L)).thenReturn(coupon);

        mockMvc.perform(get("/coupon/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("ABC123"));
    }

    @Test
    void shouldReturn404WhenCouponNotFound() throws Exception {
        when(findCouponUseCase.execute(1L))
                .thenThrow(new CouponNotFoundException());

        mockMvc.perform(get("/coupon/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldDeleteCouponAndReturn204() throws Exception {
        mockMvc.perform(delete("/coupon/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturn400WhenRequestIsInvalid() throws Exception {
        mockMvc.perform(post("/coupon")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "code", "",
                                "description", "",
                                "discountValue", 0.1,
                                "expirationDate", LocalDate.now().minusDays(1).toString()
                        ))))
                .andExpect(status().isBadRequest());
    }
}