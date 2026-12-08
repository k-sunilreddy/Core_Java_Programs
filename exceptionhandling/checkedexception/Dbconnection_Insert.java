package com.exceptionhandling.checkedexception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// connecting the DB from java program to insert the data into database table and display on the console.
public class Dbconnection_Insert {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("Main Method Started..!");
		System.out.println("Demostrating the Database Connection with Insert Operation..!");
		try
		{
			
		// load and register the Driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// Establish the database connection
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/employee78","root","root");
		
		// SQL Query
		String query="Insert into emp_info"+"(empno,city,department,ename,salary) values(?,?,?,?,?)";
		
		// Create a statement
		PreparedStatement ps=con.prepareStatement(query);
		
		//set values
		ps.setInt(1, 8);
		ps.setString(2, "Hyderabad");
		ps.setString(3,"IT");
		ps.setString(4, "Viswanath");
		ps.setDouble(5,50000);
		
		// execute the query
		int rows=ps.executeUpdate();
		
		// display the result
		if(rows > 0)
		{
			System.out.println("Data inserted successfully");
		}
		
		// close the resources
		ps.close();
		con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
