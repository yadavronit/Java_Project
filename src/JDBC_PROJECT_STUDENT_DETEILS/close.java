package JDBC_PROJECT_STUDENT_DETEILS;

class close implements Runnable{
	
	@Override
	public void run() {
		
			try {
				for(int i = 0;i<10;i++) {
				Thread.sleep(100);
				System.out.print(".");
				}
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
	}	
}

