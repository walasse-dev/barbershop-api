package io.github.walasse_dev.barbershop_api.repository;

import io.github.walasse_dev.barbershop_api.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ICustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByPhone(String phone);
    Page<Customer> findAllByNameStartingWithIgnoreCase(String name, Pageable pageable);
    Page<Customer> findAllByActive(boolean active, Pageable pageable);
    Page<Customer> findAllByNameStartingWithIgnoreCaseAndActive(
            String name, boolean active, Pageable pageable
    );
}
