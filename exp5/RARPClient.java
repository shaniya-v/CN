import java.net.*;
import java.util.Scanner;

public class RARPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket();
        InetAddress server = InetAddress.getByName("localhost");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter MAC to RARP lookup: ");
        String mac = sc.nextLine().trim();
        byte[] b = mac.getBytes();
        s.send(new DatagramPacket(b, b.length, server, 7778));
        byte[] buf = new byte[256];
        DatagramPacket resp = new DatagramPacket(buf, buf.length);
        s.receive(resp);
        String ip = new String(resp.getData(),0,resp.getLength());
        System.out.println("IP for " + mac + " -> " + ip);
        s.close();
        sc.close();
    }
}
/*
Enter MAC to RARP lookup: AA:BB:CC:11:22:33
IP for AA:BB:CC:11:22:33 -> 192.168.1.2
*/
