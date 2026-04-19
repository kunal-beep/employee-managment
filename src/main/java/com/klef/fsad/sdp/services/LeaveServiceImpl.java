package com.klef.fsad.sdp.services;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.sdp.model.Employee;
import com.klef.fsad.sdp.model.Leave;
import com.klef.fsad.sdp.model.Manager;
import com.klef.fsad.sdp.repository.EmployeeRepository;
import com.klef.fsad.sdp.repository.LeaveRepository;
import com.klef.fsad.sdp.repository.ManagerRepository;

@Service
public class LeaveServiceImpl implements LeaveService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ManagerRepository managerRepository;

    @Autowired
    private LeaveRepository leaveRepository;

    @Override
    public Leave applyLeaveByEmployee(Leave leave, Long empid) {
        Employee emp = employeeRepository.findById(empid).orElse(null);
        if (emp != null) {
            leave.setEmployee(emp);
            leave.setStatus("PENDING");
            return leaveRepository.save(leave);
        }
        return null;
    }

    @Override
    public List<Leave> viewLeavesByEmployee(Long empid) {
        Employee emp = employeeRepository.findById(empid).orElse(null);
        if (emp != null) {
            return leaveRepository.findByEmployee(emp);
        }
        return Collections.emptyList();
    }

    @Override
    public List<Leave> viewAllPendingLeaves() {
        return leaveRepository.findByStatus("PENDING");
    }

    @Override
    public Leave applyLeaveByManager(Leave leave, Long managerid) {
        Manager manager = managerRepository.findById(managerid).orElse(null);
        if (manager != null) {
            leave.setManager(manager);
            leave.setStatus("PENDING");
            return leaveRepository.save(leave);
        }
        return null;
    }

    @Override
    public List<Leave> viewLeavesByManager(Long managerid) {
        Manager manager = managerRepository.findById(managerid).orElse(null);
        if (manager != null) {
            return leaveRepository.findByManager(manager);
        }
        return Collections.emptyList();
    }

    @Override
    public String updateLeaveStatus(int leaveid, String status) {
        Leave leave = leaveRepository.findById(leaveid).orElse(null);
        if (leave != null) {
            leave.setStatus(status.toUpperCase());
            leaveRepository.save(leave);
            return "Leave Status Updated to: " + status.toUpperCase();
        }
        return "Leave ID not found";
    }
}
