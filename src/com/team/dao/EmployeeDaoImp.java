package com.team.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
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
	public Employee getEmployee(long phone, String password) {
		String query = "SELECT * FROM EMPLOYEE WHERE PHONE = ? AND PASSWORD = ?";
		
		
		PreparedStatement ps = null;
		ResultSet rs = null;
		Employee em = null;
		
		
		try {
			ps=con.prepareStatement(query);
			
			ps.setLong(1, phone);
			ps.setString(2, password);
			
			rs=ps.executeQuery();
			
			while(rs.next()) {
				
				em = new Employee();
				
				em.setEid(rs.getInt("eid"));                             
				em.setEname(rs.getString("ename"));                       
				em.setPhone(rs.getLong("phone"));                          
				em.setEmail(rs.getString("email"));                        
				em.setDept(rs.getString("dept"));                        
				em.setLocation(rs.getString("location"));                     
				em.setPassword(rs.getString("password"));                      
				em.setDate(rs.getString("date")); 
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return em;
		
	}

	@Override
	public List<Employee> getEmployee() {
		
		PreparedStatement ps = null;
		String query = "SELECT * FROM EMPLOYEE";
		ResultSet rs = null;
		Employee em = null;
		
		ArrayList<Employee> al = new ArrayList<Employee>();
				
		
		try {
			ps = con.prepareStatement(query);
			
			rs = ps.executeQuery();
			
			while(rs.next()) {
				
				em = new Employee();
				em.setEid(rs.getInt("eid"));                             
				em.setEname(rs.getString("ename"));                       
				em.setPhone(rs.getLong("phone"));                          
				em.setEmail(rs.getString("email"));                        
				em.setDept(rs.getString("dept"));                        
				em.setLocation(rs.getString("location"));                     
				em.setPassword(rs.getString("password"));                      
				em.setDate(rs.getString("date")); 
				
				al.add(em);
				
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
		return al;
	}

}
