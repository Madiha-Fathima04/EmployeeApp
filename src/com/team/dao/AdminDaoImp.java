package com.team.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.team.connectors.Connect;
import com.team.dto.Admin;

public class AdminDaoImp implements AdminDao{
	
	Connection con = null;
	
	public AdminDaoImp() {
		con = Connect.getConnect();
	}

	@Override
	public boolean insertAdmin(Admin a) {
String query = "INSERT INTO ADMIN(Aname,Email,Password,Date)VALUES(?,?,?,SYSDATE())";
		
		PreparedStatement ps=null;
		int res=0;
		
		try {
			ps=con.prepareStatement(query);
			
			ps.setString(1, a.getAname());
			ps.setString(2, a.getEmail());
			ps.setString(3, a.getPassword());
			
			res= ps.executeUpdate();
			
		}catch(SQLException ex) {
			ex.printStackTrace();
	}
		
		if(res>0) {
			return true;
		}else {
			return false;
		}
	}

	
	
	@Override
	public boolean deleteAdmin(Admin a) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateAdmin(Admin a) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Admin getAdmin(String email, String password) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Admin> getAdmin() {
		// TODO Auto-generated method stub
		return null;
	}

}
