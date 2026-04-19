package com.klef.fsad.sdp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.sdp.model.Duty;
import com.klef.fsad.sdp.model.Employee;

public interface DutyRepository extends JpaRepository<Duty, Integer> {

    // Find duties by Employee object
    List<Duty> findByEmployee(Employee employee);

    // Find duties by Employee ID
    List<Duty> findByEmployeeId(Long id);

    // Find duties by Manager who assigned them
    List<Duty> findByAssingedByManagerId(Long managerId);

    // Find duties by Admin who assigned them
    List<Duty> findByAssingedByAdminId(Integer adminId);
}
