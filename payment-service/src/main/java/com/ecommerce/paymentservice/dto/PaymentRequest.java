package com.ecommerce.paymentservice.dto;
import jakarta.validation.constraints.*;
public record PaymentRequest(@NotNull @Positive Long orderId,@NotNull Boolean approved){}
