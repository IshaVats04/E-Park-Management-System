package com.birlasoft.customerportal.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.birlasoft.customerportal.exception.CustomerDatabaseException;

public class DBOracleConnection {

	private static Connection con;
	
	public static void loadDriver()throws ClassNotFoundException
	{
		 
			// Loading drivers in application first step
			
			// is creating instance of driver
		Class.forName("oracle.jdbc.driver.OracleDriver"); // driver name 
		
		// Make a Connection second step
		
		
		
	}
	
	public static Connection  getOracleConnection() throws CustomerDatabaseException
	{
		String URL="jdbc:oracle:thin:@localhost:1521:XE"; //driver type and port number and version
		String user="parking";
		String password="password";
		if(con==null)
		{
			try
			{
			   con = DriverManager.getConnection(URL,user, password);
			   System.out.println("database connection done");
			}
			catch(SQLException e)
			{
				throw new CustomerDatabaseException();
			}
		}
		return con;
	}
	
	public static  void closeConnection(Connection con) throws CustomerDatabaseException
	{
		try
		{
		if(con!=null)
		con.close();   // (SQLExceptiobn) closing connection
		}
		catch(SQLException e)
		{
			throw new CustomerDatabaseException();
		}
	}
	
	
}

	


/*
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBOracleConnection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String dbURL="jdbc:oracle:thin:@localhost:1521:XE";
		 String username="parking";
		 String password="password";
		 
		 try {
			Connection connection=DriverManager.getConnection(dbURL,username,password);
			System.out.println("Database connected");
		 } catch (SQLException e) {
			System.out.println("oops: error");
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
}
*/