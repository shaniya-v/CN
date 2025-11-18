import java.io.*;
import java.net.*;
import java.util.*;

public class TCP_EchoClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in =
            new BufferedReader(new InputStreamReader(s.getInputStream()));

        PrintWriter out =
            new PrintWriter(s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter message: ");
            String msg = sc.nextLine();

            out.println(msg);            // Send to server

            String reply = in.readLine();   // Receive echo
            System.out.println("Server Echo: " + reply);
        }
    }
}

/*
Enter message: hey
Server Echo: hey
*/
