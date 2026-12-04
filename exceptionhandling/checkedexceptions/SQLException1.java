package com.exceptionhandling.checkedexceptions;

import java.sql.*;

// connecting the DB from java program to display table row data in the console.

public class SQLException1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// load and register the jdbc Driver class
		Connection con=null;
		Statement st=null;
		ResultSet rs=null;
		try
		{
			System.out.println("Main Method Started");
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Class loaded successfully!!");
			// establish the database connection.
			con= DriverManager.getConnection("jdbc:mysql://localhost:3306/employee78","root","root");
			
			//create a statement
			st=con.createStatement();
			
			// Execute the SQL Query
			rs=st.executeQuery("select * from emp_info");
			
			// Retrieve and display data from MYSql DB.
			while(rs.next())
			{
				System.out.print(rs.getInt(1) + " ");
				System.out.print(rs.getString(2)+ " ");
				System.out.print(rs.getString(3)+ " ");
				System.out.print(rs.getString(4)+ " ");
				System.out.print(rs.getDouble(5)+ " ");
				System.out.println();
				System.out.println("----------------------------------------");
			}
		}
		
		//close the database resources
		finally 
		{
			if(rs!=null)
			{
				rs.close();
			}
			if(st!=null)
			{
				st.close();
			}
			if(con!=null)
			{
				con.close();
			}
			
		}
		
	}

}
