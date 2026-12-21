package com.igor.EcoPathAPI.authorization.domain.dto.user.request;

import jakarta.validation.constraints.NotBlank;

public record LoginUserRequestDTO(@NotBlank String userName, @NotBlank String password) {
}
