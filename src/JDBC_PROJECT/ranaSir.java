package JDBC_PROJECT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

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

class student{
	
	String name;
	int age;
	String gender;
	String email;
	Long mobile;
	String city;
	int id;
	
	student(String name,int age,String gender,String email,Long mobile,String city){
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.email = email;
		this.mobile = mobile;
		this.city = city;
	}
	
	student(String name,int age,String gender,String email,Long mobile,String city, int id){
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.email = email;
		this.mobile = mobile;
		this.city = city;
		this.id = id;
	}
	
}

 class StudentFILL{
	
	
	Connection con = DBconnect.getConnection();
	
	 void insertstudent(student s) throws Exception {
		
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
		 
		 String query ="SELECT * FROM STUDENT";
		 PreparedStatement ps = con.prepareStatement(query);
		 ResultSet rs = ps.executeQuery();
		 while(rs.next()) {
			 
			 System.out.println("Name"+"- "+rs.getString("name"));
			 System.out.println("AGE"+"- "+rs.getInt("age"));
			 System.out.println("GENDER"+"- "+rs.getString("gender"));
			 System.out.println("EMAIL"+"- "+rs.getString("email"));
			 System.out.println("MO.NUM"+"- "+rs.getInt("mobile"));
			 System.out.println("CITY"+"- "+rs.getString("city"));
			 System.out.println();
			 System.out.println("----------------------------------------2----------------------------------------------------");
			 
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

class close implements Runnable{

	@Override
	public void run() {
		
			try {
				for(int i = 0;i<10;i++) {
				Thread.sleep(400);
				System.out.print(".");
				}
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println();
			System.out.println("Thank u");
	}	
}





public class ranaSir {

	public static void main(String[] args) throws Exception {
		
		Scanner sc = new Scanner(System.in);
		
		StudentFILL dl = new StudentFILL();
		while(true) {
			System.out.println("\n======This is Your Choice =====");
			System.out.println("1 insert Data");
			System.out.println("2 Show Data");
			System.out.println("3 Update Data");
			System.out.println("4 Delete Data");
			System.out.println("5 Exit");
			
			System.out.println("\nEnter Your Choise");
			int choise = sc.nextInt();
			sc.nextLine();
			if(choise == 1) {
				
				System.out.println("\nEnter Name ");
				String n = sc.nextLine();
				
				System.out.println("Enter age ");
				int a = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter gender ");
				String g = sc.nextLine();
				System.out.println("Enter email ");
				String e = sc.nextLine();
				
				System.out.println("Enter mobile ");
				long m = sc.nextLong();
				sc.nextLine();
				System.out.println("Enter city ");
				String c = sc.nextLine();
				
				
				
				student s = new student(n,a,g,e,m,c);
				dl.insertstudent(s);
			}
			else if (choise == 2) {
				
				dl.Display();
				
			}
			else if(choise == 3){
				
				System.out.println("Update Name ");
				String n = sc.nextLine();
				
				System.out.println("Update age ");
				int a = sc.nextInt();
				sc.nextLine();
				
				System.out.println("Update gender ");
				String g = sc.nextLine();
				
				System.out.println("Update email ");
				String e = sc.nextLine();
				
				System.out.println("Update mobile ");
				long m = sc.nextLong();
				
				sc.nextLine();
				System.out.println("Update city ");
				String c = sc.nextLine();
				
				System.out.println("insert id ");
				int i = sc.nextInt();
				
//				student s = new student(n,a,g,e,m,c,i);
				dl.updateData(n,a,g,e,m,c,i);
				
				
			}
			else if(choise == 4){
				
				System.out.println("insert id ");
				int i = sc.nextInt();
				
				dl.DeleteData(i);
				
			}
			else {
				close c  = new close();
				Thread th = new Thread(c);
				th.start();
				
				break;
			}
		}

	}

	

}
