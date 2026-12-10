package com.team.user;

import java.util.Scanner;

import com.team.dao.EmployeeDao;
import com.team.dao.EmployeeDaoImp;
import com.team.dto.Employee;

public class UpdateEmp {
	
	public static void updateEmp(Employee e) {
		
		EmployeeDao et = new EmployeeDaoImp();
		
        Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter name:");
		e.setEname(sc.next());
	
		
		System.out.println("Enter dept:");
		e.setDept(sc.next());
		
		System.out.println("Enter location:");
		e.setLocation(sc.next());
		
		if(et.updateEmployee(e)) {
			System.out.println("Update successful!");
		}
		else {
			System.out.println("Update failed!");
		}
	}
		
		public static void updateEmp() {
			
			Employee e = new Employee();
            
			EmployeeDao et = new EmployeeDaoImp();
			
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("Enter employee id:");
	        e.setEid(sc.nextInt());
			
			System.out.println("Enter name:");
			e.setEname(sc.next());
		
			System.out.println("Enter dept:");
			e.setDept(sc.next());
			
			System.out.println("Enter location:");
			e.setLocation(sc.next());
			
			
			if(et.updateEmployee(e)) {
				System.out.println("Update successful!");
			}
			else {
				System.out.println("Update failed!");
			}
		
			
		}
			
			
		
		
		
	}

