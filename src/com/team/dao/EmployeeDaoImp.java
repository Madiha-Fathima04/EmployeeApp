package com.team.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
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
		 String query = "UPDATE EMPLOYEE SET ENAME=?, EMAIL=?, PHONE=?, DEPT=?, LOCATION=?, PASSWORD=? WHERE EID=?";

		    PreparedStatement ps = null;

		    int res = 0;

		    try {

		        ps = con.prepareStatement(query);

		        ps.setString(1, e.getEname());

		        ps.setString(2, e.getEmail());

		        ps.setLong(3, e.getPhone());

		        ps.setString(4, e.getDept());

		        ps.setString(5, e.getLocation());

		        ps.setString(6, e.getPassword());

		      

		        res = ps.executeUpdate();

		    } catch (SQLException ex) {

		        ex.printStackTrace();

		    }

		    if(res > 0) {
		        return true;
		    }
		    else {
		        return false;
		    }
	}

	@Override
	public Employee getEmployee(long phone, String password) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employee> getEmployee() {
		// TODO Auto-generated method stub
		return null;
	}

}
