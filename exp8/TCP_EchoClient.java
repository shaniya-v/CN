import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCP_EchoClient {
    public static void main(String[] args) throws Exception {
        String host = "localhost"; int port=8888;
        try (Socket s = new Socket(host, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
             PrintWriter out = new PrintWriter(s.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connected to echo server. Type 'exit' to quit.");
            while (true) {
                String msg = sc.nextLine();
                out.println(msg);
                if ("exit".equalsIgnoreCase(msg)) break;
                String reply = in.readLine();
                System.out.println("Server: " + reply);
            }
        }
    }
}
