package com.team.dao;

import java.sql.Connection;
import java.util.List;

import com.team.connectors.Connect;
import com.team.dto.Employee;

public class EmployeeDaoImp implements EmployeeDao{
	
	Connection con = null;
	
	public EmployeeDaoImp() {
		con = Connect.getConnect();
	}

	@Override
	public boolean insertEmployee(Employee e) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean deleteEmployee(Employee e) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateEmployee(Employee e) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean getEmployee(long phone, String password) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Employee> getEmployee() {
		// TODO Auto-generated method stub
		return null;
	}

}
