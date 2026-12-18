package io.github.walasse_dev.barbershop_api.exception;

import lombok.Builder;

@Builder
public record ErrorResponse(
        int status,
        String message
) {
}
