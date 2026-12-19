package com.codefortechsolutions.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record OrderRequest(
        @NotBlank @Size(max = 120) String productName,
        @NotNull @Positive Integer quantity
) {}
