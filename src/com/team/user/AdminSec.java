package com.team.user;

import java.util.List;
import java.util.Scanner;


import com.team.dao.AdminDao;
import com.team.dao.AdminDaoImp;
import com.team.dto.Admin;

public class AdminSec {
	
	public static void adminSec(Admin a) {
		
		AdminDao at = new AdminDaoImp();
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("1. Add admin");
			System.out.println("2. Remove admin");
			System.out.println("3. Modify your details");
			System.out.println("4. View all admin details");
			System.out.println("5. Exit");
			
			System.out.println("Enter your choice:");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1: 
				InsertAdmin.insertAdmin();
				break;
			
			case 2:
				DeleteAdmin.deleteAdmin();
				break;
			
			case 3:
				UpdateAdmin.updateAdmin(a);
				break;
				
			case 4:
				List<Admin> al = at.getAdmin();
				for(Admin a1:al) {
					System.out.println(a1);
				}
				break;
				
			case 5:
				System.exit(0);
				break;
			}
		}
		
	}

}
