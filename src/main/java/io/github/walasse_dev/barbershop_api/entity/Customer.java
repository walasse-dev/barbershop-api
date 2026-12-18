package io.github.walasse_dev.barbershop_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "customers")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class Customer extends Person {

    @NotNull(message = "Registration date is required")
    @PastOrPresent(message = "The date cannot be in the future")
    @Column(name = "registration_date")
    private LocalDate registrationDate;

    @Column(name = "loyalty_points")
    private int loyaltyPoints;

    private boolean active;

    public Customer(String name, String phone, String email) {
        super(name, phone, email);
        this.registrationDate = LocalDate.now();
        this.loyaltyPoints = 0;
        this.active = true;
    }
}
