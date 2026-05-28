package JDBC_basic_lerning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class jdbc_update_table {

	public static void main(String[] args) throws Exception {
		
		String name = "jabalpur";
//		String grade = "A";
		int id = 109;
		
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/collage2","root","root");
		PreparedStatement ps = con.prepareStatement("update student set city = ? where rollno = ?");
		ps.setString(1, name);
		ps.setInt(2, id);
		
		int i = ps.executeUpdate();
		if(i>0)System.out.println("Sucesses");
		else System.out.println("Fail..");
	}

}
