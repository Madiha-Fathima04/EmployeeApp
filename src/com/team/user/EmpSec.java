package com.team.user;

import java.util.List;
import java.util.Scanner;

import com.team.dao.EmployeeDao;
import com.team.dao.EmployeeDaoImp;
import com.team.dto.Admin;
import com.team.dto.Employee;

public class EmpSec {
	
	public static void empSec() {
		
		EmployeeDao et = new EmployeeDaoImp();
		
        Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("1. Add employee");
			System.out.println("2. Remove employee");
			System.out.println("3. Modify employee");
			System.out.println("4. View all employee details");
			System.out.println("5. Exit");
			
			System.out.println("Enter your choice:");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1: 
				InsertEmp.insertEmp();
				break;
			
			case 2:
				DeleteEmp.deleteEmp();
				break;
			
			case 3:
				UpdateEmp.updateEmp();
				break;
				
			case 4:
				List<Employee> al = et.getEmployee();
				for(Employee e1:al) {
					System.out.println(e1);
				}
				break;
				
			case 5:
				System.exit(0);
				break;
			}
		}
		
	}

}
