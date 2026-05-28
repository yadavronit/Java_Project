package JDBC_PROJECT_STUDENT_DETEILS;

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


