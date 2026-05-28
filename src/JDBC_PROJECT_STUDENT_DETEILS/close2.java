package JDBC_PROJECT_STUDENT_DETEILS;

class close2 implements Runnable{

	@Override
	public void run() {
		
			try {
				for(int i = 0;i<10;i++) {
				Thread.sleep(150);
				}
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
	}	
}
class close3 implements Runnable{

	@Override
	public void run() {
		
			try {
				for(int i = 0;i<10;i++) {
				Thread.sleep(150);
				System.out.print(".");
				}
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
		
	}	
}

