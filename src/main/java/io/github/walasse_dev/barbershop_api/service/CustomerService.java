package io.github.walasse_dev.barbershop_api.service;

import io.github.walasse_dev.barbershop_api.dto.request.CustomerRequestDto;
import io.github.walasse_dev.barbershop_api.dto.response.CustomerResponseDTO;
import io.github.walasse_dev.barbershop_api.entity.Customer;
import io.github.walasse_dev.barbershop_api.exception.BadRequestException;
import io.github.walasse_dev.barbershop_api.exception.ConflictException;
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

        return customerToResponse(customer);
    }

    public CustomerResponseDTO findById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with ID " + id + " not found"));

        return customerToResponse(customer);
    }

    public Page<CustomerResponseDTO> findAll(String name, Boolean active, Pageable pageable) {
        boolean hasName = name != null && !name.isBlank();
        Page<Customer> customers;

        if (hasName && active != null) {
            customers = customerRepository
                    .findAllByNameStartingWithIgnoreCaseAndActive(name.strip(), active, pageable);
        } else if (hasName) {
            customers = customerRepository
                    .findAllByNameStartingWithIgnoreCase(name.strip(), pageable);
        } else if (active != null) {
            customers = customerRepository.findAllByActive(active, pageable);
        } else {
            customers = customerRepository.findAll(pageable);
        }

        return customers.map(this::customerToResponse);
    }

    public CustomerResponseDTO update(Long id, CustomerRequestDto customerRequestDto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with ID " + id + " not found"));

        customerRepository.findByEmail(customerRequestDto.email())
                .filter(owner -> !id.equals(owner.getId()))
                .ifPresent(owner -> {
                    throw new ConflictException("Email already exists");
                });

        customerRepository.findByPhone(customerRequestDto.phone())
                .filter(owner -> !id.equals(owner.getId()))
                .ifPresent(owner -> {
                    throw new ConflictException("Phone already exists");
                });

        customer.setName(customerRequestDto.name());
        customer.setPhone(customerRequestDto.phone());
        customer.setEmail(customerRequestDto.email());

        customerRepository.save(customer);

        return customerToResponse(customer);
    }

    public void deactivate(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with ID " + id + " not found"));

        customer.setActive(false);
        customerRepository.save(customer);
    }

    public void activate(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with ID " + id + " not found"));

        customer.setActive(true);
        customerRepository.save(customer);
    }

    private CustomerResponseDTO customerToResponse(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getPhone(),
                customer.getEmail(),
                customer.getRegistrationDate(),
                customer.getLoyaltyPoints(),
                customer.isActive()
                );
    }
}
