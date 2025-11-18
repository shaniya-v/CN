import java.io.*;
import java.net.*;

public class ChatServer {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server started... Waiting for client...");
        Socket s = ss.accept();
        System.out.println("Client connected!");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            String clientMsg = in.readLine();
            System.out.println("Client: " + clientMsg);

            System.out.print("Server: ");
            String reply = keyboard.readLine();
            out.println(reply);
        }
    }
}
