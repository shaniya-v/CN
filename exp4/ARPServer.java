import java.net.*;
import java.util.*;

public class ARPServer {
    public static void main(String[] args) throws Exception {
        Map<String,String> table = new HashMap<>();
        table.put("192.168.1.2","AA:BB:CC:11:22:33");
        table.put("192.168.1.3","AA:BB:CC:44:55:66");

        DatagramSocket ds = new DatagramSocket(7777);
        System.out.println("ARP Server on 7777");
        while (true) {
            byte[] buf = new byte[256];
            DatagramPacket p = new DatagramPacket(buf, buf.length);
            ds.receive(p);
            String ip = new String(p.getData(),0,p.getLength()).trim();
            System.out.println("Lookup for IP: " + ip);
            String mac = table.getOrDefault(ip, "NOT_FOUND");
            byte[] out = mac.getBytes();
            ds.send(new DatagramPacket(out, out.length, p.getAddress(), p.getPort()));
        }
    }
}
