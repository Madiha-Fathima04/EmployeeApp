package com.team.user;

import java.util.Scanner;

import com.team.dao.AdminDao;
import com.team.dao.AdminDaoImp;
import com.team.dto.Admin;



public class InsertAdmin {
	
	public static void insertAdmin() {
		
		Scanner sc = new Scanner(System.in);
		AdminDao at = new AdminDaoImp();  
		Admin a = new Admin();
		
		System.out.println("Enter name:");
		a.setAname(sc.next());
		
	
		System.out.println("Enter email:");
		a.setEmail(sc.next());
		
		
		System.out.println("Enter password:");
		String password = sc.next();
		
		System.out.println("Confirm password:");
		String confirm = sc.next();
		
		if(password.equals(confirm)) {
			a.setPassword(password);
			
			 if(at.insertAdmin(a)) {
				 System.out.println("Admin added successfully!");
			 }
			 else {
				 System.out.println("Admin signup failed!");
			 }
			
		}
		else {
			System.err.println("Password mismatch!");
		}
		
	}

}
