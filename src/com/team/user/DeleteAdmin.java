package com.team.user;

import java.util.Scanner;

import com.team.dao.AdminDao;
import com.team.dao.AdminDaoImp;
import com.team.dto.Admin;

public class DeleteAdmin {
	
	public static void deleteAdmin() {
		
		Scanner sc = new Scanner(System.in);
		
		AdminDao at = new AdminDaoImp();
		
		Admin a = new Admin();
		
		System.out.println("Enter ID:");	
		a.setAid(sc.nextInt());
		
		if(at.deleteAdmin(a)) {
			System.out.println("Admin deleted succesfully!");
		}
		else {
			System.out.println("Admin not found!");
		}
		
	}

}
