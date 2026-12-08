package com.java.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnectionDemo {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("asdad");
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79", "root", "Ggppp@400");
		
		Statement stmt = conn.createStatement();
		
		String query = "select * from course";
		
		ResultSet rs = stmt.executeQuery(query);
		
		while(rs.next()) {
			
			System.out.println(rs.getInt(1) + " ");
			
			System.out.println(rs.getString(2)+ " ");
			System.out.println(rs.getInt(3)+ " ");
			System.out.println(rs.getString(4)+ " ");
			System.out.println("-------------------------------");
			
		}
		
	}

}
