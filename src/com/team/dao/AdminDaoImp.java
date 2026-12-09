package com.team.dao;

import java.sql.Connection;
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
		// TODO Auto-generated method stub
		return false;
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
	public boolean getAdmin(String email, String password) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Admin> getAdmin() {
		// TODO Auto-generated method stub
		return null;
	}

}
