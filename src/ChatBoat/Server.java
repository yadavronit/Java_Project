package ChatBoat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	
	
	
	ServerSocket server ;
	Socket socket ;
	
	BufferedReader br;
	PrintWriter out;
	
	
	public Server(){
		
	try {
		server = new ServerSocket(5000);
		System.out.println("Server is Ready to accpect Connnertion");
		System.out.println("Waitin...");
		socket =server.accept();
		
		br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		out = new PrintWriter(socket.getOutputStream());
		
		StartReading();
		StartWriding();
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	
	}


	public void StartReading(){
		
//		Thread read karke data rahega
		Runnable r1=()->{
			System.out.println("Writing Statert");
			while(true) {
				try{
					String msg = br.readLine();
					if(msg.equals("exit")) {
						System.out.println("Clint Terminate the chat");
						break;
				}
				
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
		};
		new Thread(r1).start();
		
	}
	
	public void StartWriding()  {  
		
		// Thread - data user lega and send karega Clint tak
		

			Runnable r2=()->{
			System.out.println("Writer Stated");
				while(true){
					try {
					BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in)); 
					String content = br1.readLine();
					out.println(content);
					out.flush();
					
					}catch(Exception e) {
						e.printStackTrace();
					}
				}
				
				};
				
				new Thread(r2).start();
	}





	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Server();
	}

}
