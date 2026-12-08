package com.team.dao;

import java.util.List;

import com.team.dto.Admin;

public interface AdminDao {
	
	public boolean insertAdmin(Admin a);
	public boolean deleteAdmin(Admin a);
	public boolean updateAdmin(Admin a);
	public boolean getAdmin(String email, String password);
	public List<Admin> getAdmin();

}
