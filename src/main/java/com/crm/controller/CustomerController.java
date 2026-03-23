package com.crm.controller;

import com.crm.models.Customer;
import com.crm.payload.request.CustomerRequest;
import com.crm.payload.response.MessageResponse;
import com.crm.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    CustomerRepository customerRepository;

    // 1. Get all customers
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerRepository.findAll());
    }

    // 2. Get customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        if (customer.isPresent()) {
            return ResponseEntity.ok(customer.get());
        } else {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Customer not found!"));
        }
    }

    // 3. Add new customer
    @PostMapping
    public ResponseEntity<?> createCustomer(@Valid @RequestBody CustomerRequest customerRequest) {
        if (customerRepository.existsByEmail(customerRequest.getEmail())) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse("Error: Email is already in use by another customer!"));
        }

        Customer customer = new Customer(
                customerRequest.getFirstName(),
                customerRequest.getLastName(),
                customerRequest.getEmail(),
                customerRequest.getPhone(),
                customerRequest.getCompany());

        if (customerRequest.getStatus() != null) {
            customer.setStatus(customerRequest.getStatus());
        }
        if (customerRequest.getNotes() != null) {
            customer.setNotes(customerRequest.getNotes());
        }

        customerRepository.save(customer);
        return ResponseEntity.ok(new MessageResponse("Customer added successfully!"));
    }

    // 4. Update customer
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id,
            @Valid @RequestBody CustomerRequest customerRequest) {
        Optional<Customer> customerData = customerRepository.findById(id);

        if (customerData.isPresent()) {
            Customer _customer = customerData.get();

            if (!_customer.getEmail().equals(customerRequest.getEmail()) &&
                    customerRepository.existsByEmail(customerRequest.getEmail())) {
                return ResponseEntity.badRequest()
                        .body(new MessageResponse("Error: Email is already in use by another customer!"));
            }

            _customer.setFirstName(customerRequest.getFirstName());
            _customer.setLastName(customerRequest.getLastName());
            _customer.setEmail(customerRequest.getEmail());
            _customer.setPhone(customerRequest.getPhone());
            _customer.setCompany(customerRequest.getCompany());
            if (customerRequest.getStatus() != null) {
                _customer.setStatus(customerRequest.getStatus());
            }
            _customer.setNotes(customerRequest.getNotes());

            customerRepository.save(_customer);
            return ResponseEntity.ok(new MessageResponse("Customer updated successfully!"));
        } else {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Customer not found!"));
        }
    }

    // 5. Delete customer - Admin only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return ResponseEntity.ok(new MessageResponse("Customer deleted successfully!"));
        } else {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Customer not found!"));
        }
    }

    // 6. Get customers by status (for filtering/analytics)
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Customer>> getCustomersByStatus(@PathVariable String status) {
        return ResponseEntity.ok(customerRepository.findByStatus(status));
    }

    // 7. Get statistics summary
    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        long total = customerRepository.count();
        long leads = customerRepository.countByStatus("LEAD");
        long active = customerRepository.countByStatus("ACTIVE");
        long prospect = customerRepository.countByStatus("PROSPECT");
        long inactive = customerRepository.countByStatus("INACTIVE");
        return ResponseEntity.ok(new java.util.HashMap<>() {
            {
                put("total", total);
                put("leads", leads);
                put("active", active);
                put("prospect", prospect);
                put("inactive", inactive);
            }
        });
    }
}
