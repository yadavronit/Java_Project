package JDBC_basic_lerning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class user_input {

	public static void main(String[] args) throws Exception {
		
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter Name : ");
		String name =sc.nextLine();
		
		System.out.println("Enter Email : ");
		String email =sc.nextLine();
		
		System.out.println("Enter Gender : ");
		String gender =sc.nextLine();
		
		System.out.println("Enter City : ");
		String city =sc.nextLine();
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdvc","root","root");
		PreparedStatement ps = con.prepareStatement("insert into student2 values('"+name+"' ,'"+email+"','"+gender+"','"+city+"')");
		int i = ps.executeUpdate();
		if(i>0)System.out.println("Sucesses..");
		else System.out.println("Fail..");

	}

}
