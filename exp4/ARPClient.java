import java.net.*;
import java.util.Scanner;

public class ARPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket();
        InetAddress server = InetAddress.getByName("localhost");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter IP to ARP lookup: ");
        String ip = sc.nextLine().trim();
        byte[] b = ip.getBytes();
        s.send(new DatagramPacket(b, b.length, server, 7777));
        byte[] buf = new byte[256];
        DatagramPacket resp = new DatagramPacket(buf, buf.length);
        s.receive(resp);
        String mac = new String(resp.getData(),0,resp.getLength());
        System.out.println("MAC for " + ip + " -> " + mac);
        s.close();
        sc.close();
    }
}
