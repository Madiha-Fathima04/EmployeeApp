package com.team.user;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("Login as:");
			System.out.println("1. Admin");
			System.out.println("2. Employee");
			System.out.println("3. Exit");
			
			System.out.println();
			
			System.out.println("Enter your choice:");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				LoginAdmin.loginadmin();
				break;
				
			case 2: 
				LoginEmp.loginemp();
				break;
				
				
			case 3:
				System.exit(0);
				break;
			
			default:
				System.err.println("Please enter a valid choice!");
				break;
			}
			
		}

	}

}
