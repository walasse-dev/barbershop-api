package io.github.walasse_dev.barbershop_api.dto.response;

import java.time.LocalDate;

public record CustomerResponseDTO(
        Long id,
        String name,
        String phone,
        String email,
        LocalDate registrationDate,
        int loyaltyPoints,
        boolean active
        ) {
}
