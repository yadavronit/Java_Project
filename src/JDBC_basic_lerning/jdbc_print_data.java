package JDBC_basic_lerning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class jdbc_print_data {
	
	public static void main(String [] args) throws Exception {
		
		Connection con = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/collage2","root","root");
		PreparedStatement ps =con.prepareStatement("select * from student");
		ResultSet rs =ps.executeQuery();
		while(rs.next()){
			int rollno =rs.getInt("rollno") ;
			String name = rs.getString("name");
			int marks  = rs.getInt("marks");
			String city = rs.getString("city");
			 String grade = rs.getString("grade") ;
			 
			 System.out.println(rollno+" "+name+" "+marks+" "+city+" "+"-"+grade );
			 
		}
	}	
	

}
