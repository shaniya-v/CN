import java.io.*;
import java.net.*;

public class TCP_EchoServer {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Echo Server Running...");

        Socket s = ss.accept();
        System.out.println("Client Connected");

        BufferedReader in =
            new BufferedReader(new InputStreamReader(s.getInputStream()));

        PrintWriter out =
            new PrintWriter(s.getOutputStream(), true);

        while (true) {
            String msg = in.readLine();      // Receive from client
            if (msg == null) break;

            System.out.println("Client: " + msg);

            out.println(msg);               // Echo back
        }

        s.close();
        ss.close();
    }
}

/*
Echo Server Running...
Client Connected
Client: helo
Client: oi
Client: hello
*/
