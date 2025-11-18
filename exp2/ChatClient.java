import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);
        System.out.println("Connected to server!");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            System.out.print("Client: ");
            String msg = keyboard.readLine();
            out.println(msg);

            String reply = in.readLine();
            System.out.println("Server: " + reply);
        }
    }
}
