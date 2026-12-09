package com.team.dao;

import java.util.List;

import com.team.dto.Employee;

public interface EmployeeDao {
	
	public boolean insertEmployee(Employee e);
	public boolean deleteEmployee(Employee e);
	public boolean updateEmployee(Employee e);
	public Employee getEmployee(long phone, String password);
	public List<Employee> getEmployee();

}
