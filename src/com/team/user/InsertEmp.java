package com.team.user;

import java.util.Scanner;

import com.team.dao.EmployeeDao;
import com.team.dao.EmployeeDaoImp;
import com.team.dto.Employee;


public class InsertEmp {
	
	public static void insertEmp() {
		Scanner sc = new Scanner(System.in);
		EmployeeDao et = new EmployeeDaoImp(); 
		Employee e = new Employee();
		
		System.out.println("Enter name:");
		e.setEname(sc.next());
		
		System.out.println("Enter email:");
		e.setEmail(sc.next());
		
		System.out.println("Enter phone:");
		e.setPhone(sc.nextLong());

		System.out.println("Enter dept:");
		e.setDept(sc.next());

		System.out.println("Enter location:");
		e.setLocation(sc.next());
		
		
		System.out.println("Enter password:");
		String password = sc.next();
		
		System.out.println("Confirm password:");
		String confirm = sc.next();
		
		if(password.equals(confirm)) {
			e.setPassword(password);
			
			 if(et.insertEmployee(e)) {
				 System.out.println("Employee added successfully!");
			 }
			 else {
				 System.out.println("Employee signup failed!");
			 }
			
		}
		else {
			System.err.println("Password mismatch!");
		}
	}

}
