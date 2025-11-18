import java.net.*;
import java.io.*;

public class UDP_EchoClient {
    public static void main(String[] args) {
        try {
            DatagramSocket clientSocket = new DatagramSocket();
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            InetAddress serverIP = InetAddress.getByName("localhost");
            int serverPort = 9876;

            while (true) {
                System.out.print("Enter message: ");
                String msg = br.readLine();
                if(msg.equalsIgnoreCase("exit")) break;

                byte[] sendData = msg.getBytes();
                byte[] receiveData = new byte[1024];

                // Send message to server
                DatagramPacket sendPacket =
                        new DatagramPacket(sendData, sendData.length, serverIP, serverPort);
                clientSocket.send(sendPacket);

                // Receive echoed message
                DatagramPacket receivePacket =
                        new DatagramPacket(receiveData, receiveData.length);
                clientSocket.receive(receivePacket);

                String echoMsg = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Echo from server: " + echoMsg);
            }

            clientSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
/*
Enter message: hey
Echo from server: hey
Enter message:
*/
