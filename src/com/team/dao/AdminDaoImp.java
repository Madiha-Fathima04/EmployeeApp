package com.team.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.SQLException;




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
		String query="delete from admin where aid=?";
		PreparedStatement ps=null;
		int i = 0;
		
		try {
		ps=con.prepareStatement(query);
		
		ps.setInt(1,a.getAid());
		i=ps.executeUpdate();		
			
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		if(i > 0) {
			return true;
		}
		else {
			return false;
		}
	}

	@Override
	public boolean updateAdmin(Admin a) {


String query = "UPDATE ADMIN SET ANAME=?, EMAIL=?, PASSWORD=? WHERE AID=?";

		    PreparedStatement ps = null;

		    int res = 0;

		    try {
		        ps = con.prepareStatement(query);

		        ps.setString(1, a.getAname());
		        ps.setString(2, a.getEmail());
		        ps.setString(3, a.getPassword());
		        ps.setInt(4, a.getAid());

		        res = ps.executeUpdate();

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    if (res > 0) {
		        return true;
		    }
		    else {
		        return false;
		    }
	}

	@Override
	public Admin getAdmin(String email, String password) {
		String query = "SELECT * FROM ADMIN WHERE EMAIL = ? AND PASSWORD = ?";
		
		
		PreparedStatement ps = null;
		ResultSet rs = null;
		Admin a = null;
		
		try {
			ps = con.prepareStatement(query);
			
			ps.setString(1, email);
			ps.setString(2, password);
			
			rs=ps.executeQuery();
			
			while(rs.next()) {
				
				a = new Admin();
			
				a.setAid(rs.getInt("aid"));
				a.setAname(rs.getString("aname"));
				a.setEmail(rs.getString("email"));
				a.setPassword(rs.getString("password"));
			}
			
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return a;
		
	}

	@Override
	public List<Admin> getAdmin() {
		
		PreparedStatement ps = null;
		String query = "SELECT * FROM ADMIN";
		ResultSet rs = null;
		Admin a = null;
		
		ArrayList<Admin> al = new ArrayList<Admin>();
				
		
		try {
			ps = con.prepareStatement(query);
			
			rs = ps.executeQuery();
			
			while(rs.next()) {
				
				a = new Admin();
				
				a.setAid(rs.getInt("aid"));                             
				a.setAname(rs.getString("aname"));                                                 
				a.setEmail(rs.getString("email"));                                            
				a.setPassword(rs.getString("password"));                      
				a.setDate(rs.getString("date")); 
				
				al.add(a);
				
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
		return al;
	}

}
