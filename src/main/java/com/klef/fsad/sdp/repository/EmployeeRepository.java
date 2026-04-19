package com.klef.fsad.sdp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.fsad.sdp.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Search functionality
    List<Employee> findByNameContainingIgnoreCase(String name);

    Employee findByUsernameAndPassword(String username, String password);

    Employee findByUsername(String username);

    Optional<Employee> findByEmail(String email);
}
