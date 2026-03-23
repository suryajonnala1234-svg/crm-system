package com.crm.repository;

import com.crm.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Boolean existsByEmail(String email);

    List<Customer> findByStatus(String status);

    Long countByStatus(String status);
}
