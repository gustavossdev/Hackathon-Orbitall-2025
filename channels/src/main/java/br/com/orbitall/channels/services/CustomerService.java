package br.com.orbitall.channels.services;

import br.com.orbitall.channels.exceptions.ResourceNotFoundException;
import br.com.orbitall.channels.models.Customer;
import br.com.orbitall.channels.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repository;

    public Customer create(Customer customer) {
        customer.setId(UUID.randomUUID());
        customer.setCreatedAt(LocalDateTime.now());
        customer.setUpdatedAt(LocalDateTime.now());
        customer.setActive(true);
        return repository.save(customer);
    }

    public Customer findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    public Iterable<Customer> findAll() {
        return repository.findAll();
    }

    public Iterable<Customer> findActiveCustomers() {
        // Simple implementation - improve later
        return repository.findAll();
    }

    public Customer update(UUID id, Customer customer) {
        Customer existingCustomer = findById(id);
        existingCustomer.setFullName(customer.getFullName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhone(customer.getPhone());
        existingCustomer.setUpdatedAt(LocalDateTime.now());
        return repository.save(existingCustomer);
    }

    public Customer delete(UUID id) {
        Customer existingCustomer = findById(id);
        existingCustomer.setActive(false);
        existingCustomer.setUpdatedAt(LocalDateTime.now());
        return repository.save(existingCustomer);
    }
}