import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        String host = "localhost";
        int port = 9000;
        Socket socket = new Socket(host, port);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        // Thread to read from server
        new Thread(() -> {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    System.out.println("[Server] " + line);
                }
            } catch (IOException e) { System.out.println("Disconnected from server."); }
        }).start();

        // Read from user and send
        while (true) {
            String msg = sc.nextLine();
            out.println(msg);
            if ("exit".equalsIgnoreCase(msg)) break;
        }

        socket.close();
        sc.close();
    }
}
