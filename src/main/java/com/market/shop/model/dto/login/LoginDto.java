package com.market.shop.model.dto.login;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record LoginDto(@NotNull String email, @NotNull String password) {
}
