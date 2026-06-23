package com.codealpha.dataredundancy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerData, Long> {
    // This function automatically generates a query to look for matching emails
    boolean existsByEmail(String email);
}