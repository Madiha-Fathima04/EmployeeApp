package com.team.user;

import java.util.Scanner;

import com.team.dao.AdminDao;
import com.team.dao.AdminDaoImp;
import com.team.dto.Admin;

public class UpdateAdmin {
	
	public static void updateAdmin(Admin a) {
	
		AdminDao at = new AdminDaoImp();
		
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your updated name:");
        a.setAname(sc.next());
        
        System.out.println("Enter your updated password:");
        a.setPassword(sc.next());
		
        if(at.updateAdmin(a)) {
			System.out.println("Update successful!");
		}
		else {
			System.out.println("Update failed!");
		}
		
		
		
	
	}

}
