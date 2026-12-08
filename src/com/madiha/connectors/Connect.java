package com.madiha.connectors;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
	
	public static Connection getConnect() {
		
		Connection con = null;
		
		String url = "jdbc:mysql://localhost:3306/studentapp";
		String user = "root";
		String password = "tiger";
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			DriverManager.getConnection(url, user, password);
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return con;
	}
	

}
