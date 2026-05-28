package JDBC_basic_lerning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class jdbc_delet_Table {

	public static void main(String[] args) throws Exception {
		
		int id = 113;
		
		Connection con = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/collage2","root","root");
		
		PreparedStatement ps = con.prepareStatement(
				"delete from student  where rollno = ?");
		
		ps.setInt(1, id);
		
		int i =ps.executeUpdate();
		
		if(i>0)System.out.println("Delete Ho gya hai Sucesses fully..!");
		else System.out.println("Delet Nahi Hua hai..");

	}

}
