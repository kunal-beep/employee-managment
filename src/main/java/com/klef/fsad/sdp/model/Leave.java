package com.klef.fsad.sdp.model;

import java.time.LocalDate;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name="leave_table")
public class Leave {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(nullable=false)
	private LocalDate startdate;
	@Column(nullable=false)
	private LocalDate enddate;
	@Column(nullable=false)
	private String reason;
	@Column(nullable=false)
	private String status;
	
	
	@ManyToOne
	@JoinColumn(name="emp_name")
	private Employee employee;
	
	@ManyToOne
	@JoinColumn(name="manager_name")
	private Manager manager;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public LocalDate getStartdate() {
		return startdate;
	}


	public void setStartdate(LocalDate startdate) {
		this.startdate = startdate;
	}


	public LocalDate getEnddate() {
		return enddate;
	}


	public void setEnddate(LocalDate enddate) {
		this.enddate = enddate;
	}


	public String getReason() {
		return reason;
	}


	public void setReason(String reason) {
		this.reason = reason;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Employee getEmployee() {
		return employee;
	}


	public void setManager(Manager manager) {
		this.manager=manager;
	}
	public Manager getManager() {
		return manager;
	}


	public void setEmployee(Employee employee) {
		this.employee = employee;
	}


	@Override
	public String toString() {
		return "Leave [id=" + id + ", startdate=" + startdate + ", enddate=" + enddate + ", reason=" + reason
				+ ", status=" + status + ", employee=" + employee + ", manager=" + manager + "]";
	}






	
	
	

}
