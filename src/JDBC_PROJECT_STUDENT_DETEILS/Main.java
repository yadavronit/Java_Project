package JDBC_PROJECT_STUDENT_DETEILS;

import java.util.Scanner;



public class Main {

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
					
//					student s = new student(n,a,g,e,m,c,i);
					dl.updateData(n,a,g,e,m,c,i);
					
					
				}
				else if(choise == 4){
					
					System.out.println("insert id ");
					int i = sc.nextInt();
					
					dl.DeleteData(i);
					
				}
				else if(choise == 5){
					close3 c  = new close3();
					Thread th3 = new Thread(c);
					th3.start();
					th3.join();
					System.out.println();
					System.out.println("Thank you! Please visit again");
					
					break;
				}
				else {
				
				System.out.println("Please Correct c6hoice");
				}
			}

	


	}

		private static void check() {
			// TODO Auto-generated method stub
			
		}

}
