package JDBC_PROJECT_STUDENT_DETEILS;

import java.sql.Connection;
import java.sql.DriverManager;

 class DBconnect{
	 
	static Connection con;
	public static Connection getConnection(){
		
	try{
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Primestep","root","root");
	}catch(Exception e) {
		System.out.println(e);
	}
	return con;
	}
}
