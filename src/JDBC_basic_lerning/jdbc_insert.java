package JDBC_basic_lerning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class jdbc_insert {

	public static void main(String[] args)throws Exception {
	
		
		String name = "Anshu";
		String email = "anshu@123";
		String gender = "Male";
		String city = "Jabalpur";
		
		
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdvc","root","root");
		
//		PreparedStatement ps =con.prepareStatement("insert into student2 values('ronit','romit@123','male','patera')");
		PreparedStatement ps =con.prepareStatement("insert into student2 values('" +name+"' ,'"+email+"' ,'"+gender+"' ,'"+city+"')");
		int i = ps.executeUpdate();
		
		if(i>0)System.out.println("Success");
		else System.out.println("Fail");
		
		
	}

}
