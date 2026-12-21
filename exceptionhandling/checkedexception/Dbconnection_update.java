package com.exceptionhandling.checkedexception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Dbconnection_update {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("Main Method Started!!");
		System.out.println("Demostrating the Database connection with Updating operation");
		
		try
		{
			// Load and Register the driver class.
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// establish the connection to database with JDBC.
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee78", "root", "root");
			
			System.out.println("Database connected successfully!!");
			
			// SQL Query
			String query = "update emp_info set salary = ? where empno=?"; 
			
			// PreparedStatement --> it is a SQL statement that represents a precompiled sql statements and stored in a 
			// PreparedStatement object. 
			// This object can then be used to efficiently execute this statement multiple times.
			
			PreparedStatement ps=con.prepareStatement(query);
			
			// Set Values
			ps.setInt(1,60000);
			ps.setInt(2, 3);
			
			// execute query
			int row=ps.executeUpdate();
			
			// Display the result
			if(row > 0)
			{
				System.out.println("Database record  is updated successfully!!");
			}
			else
			{
				System.err.println("Employee record is not found!");
			}
			ps.close();
			con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		System.out.println("Main Method Ended!!");

	}

}
