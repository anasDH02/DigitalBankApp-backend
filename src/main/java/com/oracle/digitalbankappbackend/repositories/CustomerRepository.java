package com.oracle.digitalbankappbackend.repositories;

import com.oracle.digitalbankappbackend.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author {ANAS DR}
 **/
public interface CustomerRepository extends JpaRepository<Customer,Long> {
    List<Customer> findByNameContains(String keyword);
}
