package com.rodolfo.coupon_api.infrastructure.web.controller;

import com.rodolfo.coupon_api.application.coupon.CreateCouponUseCase;
import com.rodolfo.coupon_api.application.coupon.DeleteCouponUseCase;
import com.rodolfo.coupon_api.application.coupon.FindCouponUseCase;
import com.rodolfo.coupon_api.domain.coupon.Coupon;
import com.rodolfo.coupon_api.infrastructure.web.request.CreateCouponRequest;
import com.rodolfo.coupon_api.infrastructure.web.response.CouponResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Coupon", description = "Coupon management endpoints")
@RestController
@RequestMapping("/coupon")
public class CouponController {
    private final CreateCouponUseCase createCouponUseCase;
    private final FindCouponUseCase findCouponUseCase;
    private final DeleteCouponUseCase deleteCouponUseCase;

    public CouponController(
            CreateCouponUseCase createCouponUseCase,
            FindCouponUseCase findCouponUseCase,
            DeleteCouponUseCase deleteCouponUseCase) {
        this.createCouponUseCase = createCouponUseCase;
        this.findCouponUseCase = findCouponUseCase;
        this.deleteCouponUseCase = deleteCouponUseCase;
    }

    @Operation(summary = "Create a new coupon")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Coupon created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data")
    })
    @PostMapping
    public ResponseEntity<CouponResponse> create(@RequestBody @Valid CreateCouponRequest request) {
        Coupon coupon = createCouponUseCase.execute(
                request.getCode(),
                request.getDescription(),
                request.getDiscountValue(),
                request.getExpirationDate(),
                request.isPublished()
        );
        return ResponseEntity.status(201).body(CouponResponse.from(coupon));
    }

    @Operation(summary = "Find a coupon by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Coupon found"),
            @ApiResponse(responseCode = "404", description = "Coupon not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CouponResponse> find(@PathVariable Long id) {
        Coupon coupon = findCouponUseCase.execute(id);
        return ResponseEntity.ok(CouponResponse.from(coupon));
    }

    @Operation(summary = "Delete a coupon")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Coupon deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Coupon not found"),
            @ApiResponse(responseCode = "409", description = "Coupon already deleted")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteCouponUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
