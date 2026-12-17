package io.github.walasse_dev.barbershop_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "customers")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class Customer extends Person {

    @NotNull(message = "Registration date is required")
    @PastOrPresent(message = "The date cannot be in the future")
    private LocalDate registrationDate;

    private int loyaltyPoints;
}
