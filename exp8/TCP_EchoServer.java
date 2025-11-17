import java.io.*;
import java.net.*;

public class TCP_EchoServer {
    public static void main(String[] args) throws Exception {
        int port = 8888;
        ServerSocket server = new ServerSocket(port);
        System.out.println("TCP Echo Server on " + port);
        while (true) {
            Socket sock = server.accept();
            new Thread(() -> {
                try (Socket s = sock;
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        out.println("Echo: " + line);
                    }
                } catch (IOException e) {
                    System.out.println("Client connection closed.");
                }
            }).start();
        }
    }
}
