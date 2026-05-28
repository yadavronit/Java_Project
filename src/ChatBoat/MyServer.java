package ChatBoat;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {

	public static void main(String[] args) {
		try {
			ServerSocket server=  new ServerSocket(8080);
			System.out.println("Server Stated...");
			System.out.println("open:http://localhost:8080");
			while(true) {
				Socket socket =server.accept();
				   System.out.println("New Client Connected");
				PrintWriter ps =new PrintWriter(new OutputStreamWriter(socket.getOutputStream()));
				
				
			     ps.println("HTTP/1.1 200 OK");
	                ps.println("Content-Type: text/html");
	                ps.println();
	                ps.println("<h1>Hello Browser</h1>");
	                ps.println("<h2>Java Socket Server Working</h2>");

	                ps.flush();

	                socket.close();
	            	
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
