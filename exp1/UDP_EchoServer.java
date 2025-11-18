import java.net.*;

public class UDP_EchoServer {
    public static void main(String[] args) throws Exception {
        int port = 9876;
        DatagramSocket serverSocket = new DatagramSocket(port);
        System.out.println("UDP Echo Server listening on port " + port);
        byte[] receiveBuf = new byte[1024];

        while (true) {
            DatagramPacket receivePacket = new DatagramPacket(receiveBuf, receiveBuf.length);
            serverSocket.receive(receivePacket);
            String received = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Received from " + receivePacket.getAddress() + ":" + receivePacket.getPort() + " -> " + received);

            // Echo back
            byte[] sendBuf = received.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendBuf, sendBuf.length, receivePacket.getAddress(), receivePacket.getPort());
            serverSocket.send(sendPacket);
        }
    }
}

/*
UDP Echo Server listening on port 9876
Received from /127.0.0.1:51781 -> hello
*/
