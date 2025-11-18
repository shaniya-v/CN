import java.net.*;
import java.util.*;

public class RARPServer {
    public static void main(String[] args) throws Exception {
        Map<String,String> table = new HashMap<>();
        table.put("AA:BB:CC:11:22:33","192.168.1.2");
        table.put("AA:BB:CC:44:55:66","192.168.1.3");

        DatagramSocket ds = new DatagramSocket(7778);
        System.out.println("RARP Server on 7778");
        while (true) {
            byte[] buf = new byte[256];
            DatagramPacket p = new DatagramPacket(buf, buf.length);
            ds.receive(p);
            String mac = new String(p.getData(),0,p.getLength()).trim();
            System.out.println("Lookup for MAC: " + mac);
            String ip = table.getOrDefault(mac, "NOT_FOUND");
            ds.send(new DatagramPacket(ip.getBytes(), ip.length(), p.getAddress(), p.getPort()));
        }
    }
}

/*
RARP Server on 7778
Lookup for MAC: AA:BB:CC:11:22:33
*/
