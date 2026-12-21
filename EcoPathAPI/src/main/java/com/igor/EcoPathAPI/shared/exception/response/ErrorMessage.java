package com.igor.EcoPathAPI.shared.exception.response;

import java.time.Instant;

public record ErrorMessage(
        Instant timestamp,
        Integer status,
        String error,
        String message,
        String path
) {
}
