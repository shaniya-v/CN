import java.io.*;
import java.net.*;

public class SocketHTTPClient {
    public static void main(String[] args) {

        String hostName = "example.com";   // Gmail will NOT work (blocks HTTP)
        int portNumber = 80;

        try {
            Socket socket = new Socket(hostName, portNumber);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader( 
                    new InputStreamReader(socket.getInputStream()));

            // Correct HTTP GET request format
            out.print("GET / HTTP/1.1\r\n");
            out.print("Host: " + hostName + "\r\n");
            out.print("Connection: close\r\n");
            out.print("\r\n");
            out.flush();

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println(inputLine);
            }

            socket.close();

        } catch (UnknownHostException e) {
            System.err.println("Don't know about host " + hostName);
            System.exit(1);

        } catch (IOException e) {
            System.err.println("Couldn't get I/O for the connection to " + hostName);
            System.exit(1);
        }
    }
}
