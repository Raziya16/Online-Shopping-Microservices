package com.ecommerce.orderservice.dto;
import jakarta.validation.constraints.*;
public record PlaceOrderRequest(@NotNull @Positive Long userId,
                                @NotNull @Positive Long productId,
                                @NotNull @Positive @Max(100000) Integer quantity) {}
