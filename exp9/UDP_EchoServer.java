import java.net.*;
import java.io.*;

public class UDP_EchoServer {
    public static void main(String[] args) {
        try {
            DatagramSocket serverSocket = new DatagramSocket(9876);
            byte[] receiveData = new byte[1024];
            byte[] sendData;

            System.out.println("UDP Echo Server is running on port 9876...");

            while (true) {
                DatagramPacket receivePacket =
                        new DatagramPacket(receiveData, receiveData.length);

                // Receive message from client
                serverSocket.receive(receivePacket);
                String clientMsg = new String(receivePacket.getData(), 0, receivePacket.getLength());

                System.out.println("Client: " + clientMsg);

                // Prepare data to send back (ECHO)
                sendData = clientMsg.getBytes();

                InetAddress clientIP = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();

                // Send the same message back to client
                DatagramPacket sendPacket =
                        new DatagramPacket(sendData, sendData.length, clientIP, clientPort);

                serverSocket.send(sendPacket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
/*
UDP Echo Server is running on port 9876...
Client: hey
*/
