package com.team.user;

import java.util.Scanner;

import com.team.dao.AdminDao;
import com.team.dao.AdminDaoImp;
import com.team.dto.Admin;

public class LoginAdmin {
	
	public static void loginadmin() {
		
		AdminDao at = new AdminDaoImp();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter email:");
		String email = sc.next();
		
		System.out.println("Enter password:");
		String password = sc.next();
		
		Admin a = at.getAdmin(email, password);
		
		if(a != null) {
			System.out.println("Login successful!");
			
			while(true) {
				
				System.out.println("Select a section to manage:");
				
				System.out.println("1. Admin section");
				System.out.println("2. Employee section");
				System.out.println("3. Exit");
				
				
				int choice = sc.nextInt();
				
				switch(choice) {
				case 1: 
					//Adminsec.adminsec();
					break;
				
				case 2: 
					//Empsec.empsec();
					break;
					
				case 3:
					System.exit(0);
					break;
				}
				
				}
			
			
		}
		else {
			System.out.println("Login unsuccessful!");
		}
		
		
		
	}

}
