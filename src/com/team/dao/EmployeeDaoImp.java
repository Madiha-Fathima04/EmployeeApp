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
		String query="delete from employee where phone=?";
		PreparedStatement ps=null;
		int i = 0;
		
		try {
			ps=con.prepareStatement(query);
			ps.setLong(1,e.getPhone());
				
			i=ps.executeUpdate();
			
			 		
		} catch (SQLException e1) {
			e1.printStackTrace();
	}
		 if(i>0) {
			  return true;
		  }else {
			  return false;
		  }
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
