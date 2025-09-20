package br.com.orbitall.channels.controllers;

import br.com.orbitall.channels.models.Customer;
import br.com.orbitall.channels.services.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@Valid @RequestBody Customer customer) {
        return customerService.create(customer);
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable UUID id) {
        return customerService.findById(id);
    }

    @GetMapping
    public Iterable<Customer> getAllCustomers() {
        return customerService.findActiveCustomers();
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable UUID id, @Valid @RequestBody Customer customer) {
        return customerService.update(id, customer);
    }

    @DeleteMapping("/{id}")
    public Customer deleteCustomer(@PathVariable UUID id) {
        return customerService.delete(id);
    }
}