package com.team.user;

import java.util.Scanner;

import com.team.dao.EmployeeDao;
import com.team.dao.EmployeeDaoImp;
import com.team.dto.Employee;

public class LoginEmp {
	
	public static void loginemp() {
		
		EmployeeDao et = new EmployeeDaoImp();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter phone:");
		long phone = sc.nextLong();
		
		System.out.println("Enter password:");
		String password = sc.next();
		
		Employee e = et.getEmployee(phone, password);
		
		if(e != null) {
			
			System.out.println("Login successful");
			System.out.println();
			
			while(true) {
			System.out.println("1. View Profile");
			System.out.println("2. Update Profile");
			System.out.println("3. Exit");
			
			System.out.println("Enter your choice:");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1: 
				System.out.println(e);
				break;
			
			case 2: 
				//UpdateEmp.updateemp(e);
				break;
				
			case 3:
				System.exit(0);
				break;
			}
			
			}
			
			
		}
		else {
			System.out.println("Login unsuccesful!");
		}
		
	}

}
