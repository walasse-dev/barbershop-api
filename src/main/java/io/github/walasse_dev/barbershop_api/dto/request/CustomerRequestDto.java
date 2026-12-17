package io.github.walasse_dev.barbershop_api.dto.request;

public record CustomerRequestDto(
        String name,
        String phone,
        String email
) {
}
