import java.net.*;
import java.util.Scanner;

public class UDP_EchoClient {
    public static void main(String[] args) throws Exception {
        String serverHost = "localhost";
        int serverPort = 9876;
        DatagramSocket socket = new DatagramSocket();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter message: ");
        String message = sc.nextLine();
        byte[] sendBuf = message.getBytes();
        InetAddress serverAddr = InetAddress.getByName(serverHost);

        DatagramPacket sendPacket = new DatagramPacket(sendBuf, sendBuf.length, serverAddr, serverPort);
        socket.send(sendPacket);

        byte[] recvBuf = new byte[1024];
        DatagramPacket recvPacket = new DatagramPacket(recvBuf, recvBuf.length);
        socket.receive(recvPacket);
        String received = new String(recvPacket.getData(), 0, recvPacket.getLength());

        System.out.println("Reply: " + received);
        if (message.equals(received)) {
            System.out.println("Verification: MATCH");
        } else {
            System.out.println("Verification: MISMATCH");
        }

        socket.close();
        sc.close();
    }
}
/*
Enter message: hello
Reply: hello
Verification: MATCH
*/
