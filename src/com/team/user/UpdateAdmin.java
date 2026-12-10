package com.team.user;

import java.util.Scanner;

import com.team.dto.Admin;

public class UpdateAdmin {
	
	public static void updateAdmin(Admin a) {
	
		
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your updated name:");
        a.setAname(sc.next());
        
        System.out.println("Enter your updated password:");
        a.setPassword(sc.next());
		
		
		
		
	
	}

}
