package com.klef.fsad.sdp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.fsad.sdp.model.Employee;
import com.klef.fsad.sdp.model.Leave;
import com.klef.fsad.sdp.model.Manager;

public interface LeaveRepository extends JpaRepository<Leave, Integer> {

    List<Leave> findByEmployee(Employee employee);

    List<Leave> findByManager(Manager manager);

    List<Leave> findByStatus(String status);


}
