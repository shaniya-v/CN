import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    private static final int PORT = 9000;
    private static final List<PrintWriter> clients = Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(PORT);
        System.out.println("ChatServer started on port " + PORT);

        while (true) {
            Socket clientSocket = server.accept();
            System.out.println("Client connected: " + clientSocket.getRemoteSocketAddress());
            new Thread(() -> handleClient(clientSocket)).start();
        }
    }

    private static void handleClient(Socket socket) {
        try (Socket s = socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
             PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {

            clients.add(out);
            out.println("Welcome to chat! Type 'exit' to leave.");

            String line;
            while ((line = in.readLine()) != null) {
                if (line.trim().equalsIgnoreCase("exit")) break;
                broadcast(line);
            }
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        } finally {
            System.out.println("Client disconnected: " + socketAddressSafe(socket));
            // removal handled by stream close (best-effort)
        }
    }

    private static void broadcast(String msg) {
        synchronized (clients) {
            for (PrintWriter pw : clients) {
                try { pw.println(msg); } catch (Exception ignored) {}
            }
        }
    }

    private static String socketAddressSafe(Socket s) {
        return s == null ? "unknown" : s.getRemoteSocketAddress().toString();
    }
}
