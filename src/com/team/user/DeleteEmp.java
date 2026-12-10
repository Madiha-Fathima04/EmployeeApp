package com.team.user;

import java.util.Scanner;

import com.team.dao.EmployeeDao;
import com.team.dao.EmployeeDaoImp;
import com.team.dto.Employee;

public class DeleteEmp {
	
	public static void deleteEmp() {
		
	    Scanner sc = new Scanner(System.in);
		
		EmployeeDao et = new EmployeeDaoImp();
		
		Employee e = new Employee();
		
		System.out.println("Enter ID:");	
		e.setEid(sc.nextInt());
		
		if(et.deleteEmployee(e)) {
			System.out.println("Employee deleted succesfully!");
		}
		else {
			System.out.println("Employee not found!");
		}
		
		
	}

}
