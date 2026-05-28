package JDBC_PROJECT_STUDENT_DETEILS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


 class StudentFILL{
	
	
	Connection con = DBconnect.getConnection();
	
	 void insertstudent(student s) throws Exception {
		 
		 close c  = new close();
			Thread th = new Thread(c);
			th.start();
			 th.join();
		
		 String query = "INSERT INTO student(name,age,gender,email,mobile,city) VALUES(?,?,?,?,?,?)";
		
			 PreparedStatement ps  = con.prepareStatement(query);
			 ps.setString(1, s.name);
			 ps.setInt(2, s.age);
			 ps.setString(3, s.gender);
			 ps.setString(4, s.email);
			 ps.setLong(5, s.mobile);
			 ps.setString(6 ,s.city);
			 
			 int i =ps.executeUpdate();
			 if(i>0)System.out.println("Insert Sucessfully..👍");
			 else System.out.println("Fail 😫"); 
		 
	}
	 
	 void Display() throws Exception{
		 
		 close c  = new close();
			Thread th = new Thread(c);
			th.start();
			th.join();
		 
		 String query ="SELECT * FROM STUDENT";
		 PreparedStatement ps = con.prepareStatement(query);
		 ResultSet rs = ps.executeQuery();
		 
		int count =1;
		 while(rs.next()) {
			 
			 close2 c2  = new close2();
				Thread th2 = new Thread(c2);
				th2.start();
				 th2.join();
			 System.out.println();
			 System.out.println("Name"+"- "+rs.getString("name"));
			 System.out.println("AGE"+"- "+rs.getInt("age"));
			 System.out.println("GENDER"+"- "+rs.getString("gender"));
			 System.out.println("EMAIL"+"- "+rs.getString("email"));
			 System.out.println("MO.NUM"+"- "+rs.getLong("mobile"));
			 System.out.println("CITY"+"- "+rs.getString("city"));
			 System.out.println();
			 System.out.println("----------------------------------------"+ count++ +"----------------------------------------------------");
			 
			 }
	 }
	 
	 void updateData(String name,int age,String gender,String email,Long mobile,String city,int id) throws SQLException {
		 
		 String query = "UPDATE student SET name=?, age=?, gender=?, email=?, mobile=?, city=? WHERE id=?";

		 PreparedStatement ps = con.prepareStatement(query);

		 ps.setString(1, name);
		 ps.setInt(2, age);
		 ps.setString(3, gender);
		 ps.setString(4, email);
		 ps.setLong(5, mobile);
		 ps.setString(6, city);
		 ps.setInt(7, id);

		 int i = ps.executeUpdate();

		 if(i > 0) System.out.println("Update Successfully 👍");
		 else System.out.println("Fail..!");

	 }
	 void DeleteData(int id) throws Exception {
		 
		 close c  = new close();
			Thread th = new Thread(c);
			th.start();
			th.join();
		 
		 String s ="DELETE FROM student WHERE ID = ?";
		 
		 PreparedStatement ps = con.prepareStatement(s);
		 ps.setInt(1, id);
		 int i = ps.executeUpdate();
		 if(i > 0)
		     System.out.println("Update Successfully 👍");
		 else
		     System.out.println("Fail..!");
		 
	 }
	 

	 
	
}

