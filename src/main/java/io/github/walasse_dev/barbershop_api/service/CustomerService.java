package io.github.walasse_dev.barbershop_api.service;

import io.github.walasse_dev.barbershop_api.dto.request.CustomerRequestDto;
import io.github.walasse_dev.barbershop_api.dto.response.CustomerResponseDTO;
import io.github.walasse_dev.barbershop_api.entity.Customer;
import io.github.walasse_dev.barbershop_api.exception.BadRequestException;
import io.github.walasse_dev.barbershop_api.exception.NotFoundException;
import io.github.walasse_dev.barbershop_api.repository.ICustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final ICustomerRepository customerRepository;

    public CustomerResponseDTO create(CustomerRequestDto customerRequestDto) {
        Customer customer = customerRepository.findByEmail(customerRequestDto.email())
                .orElse(null);

        if (customer != null) {
            throw new BadRequestException("Customer already exists");
        }

        customer = new Customer(
                customerRequestDto.name(),
                customerRequestDto.phone(),
                customerRequestDto.email()
        );

        customerRepository.save(customer);

        return toResponse(customer);
    }

    public CustomerResponseDTO findById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with ID " + id + " not found"));

        return toResponse(customer);
    }

    public Page<CustomerResponseDTO> findAll(String name, Pageable pageable) {
        if (name == null || name.isBlank()) {
            return customerRepository.findAll(pageable)
                    .map(this::toResponse);
        }

        return customerRepository.findAllByNameContainingIgnoreCase(name.strip(), pageable)
                .map(this::toResponse);
    }

    private CustomerResponseDTO toResponse(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getPhone(),
                customer.getEmail(),
                customer.getRegistrationDate(),
                customer.getLoyaltyPoints()
        );
    }
}
