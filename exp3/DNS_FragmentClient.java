import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class DNS_FragmentClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter domain name to query: ");
        String domain = sc.nextLine().trim();
        
        System.out.print("Enter frame size (bytes): ");
        int frameSize = sc.nextInt();
        
        DatagramSocket socket = new DatagramSocket();
        socket.setSoTimeout(5000);
        InetAddress server = InetAddress.getByName("localhost");
        
        System.out.println("\nSending DNS query for: " + domain);
        System.out.println("Requested frame size: " + frameSize + " bytes\n");
        
        String req = domain + "|" + frameSize;
        byte[] reqB = req.getBytes(StandardCharsets.UTF_8);
        socket.send(new DatagramPacket(reqB, reqB.length, server, 9999));

        // receive fragments until all reassembled
        Map<Integer, String> parts = new TreeMap<>();
        int expectedTotal = -1;
        while (true) {
            try {
                byte[] buf = new byte[512];
                DatagramPacket p = new DatagramPacket(buf, buf.length);
                socket.receive(p);
                String s = new String(p.getData(), 0, p.getLength(), StandardCharsets.UTF_8);
                // parse header seq/total|payload
                int sep = s.indexOf('|');
                String header = s.substring(0, sep);
                String payload = s.substring(sep + 1);
                String[] h = header.split("/");
                int seq = Integer.parseInt(h[0]);
                expectedTotal = Integer.parseInt(h[1]);
                parts.put(seq, payload);
                System.out.println("Received fragment " + seq + "/" + (expectedTotal-1));
                if (parts.size() == expectedTotal) break;
            } catch (SocketTimeoutException e) {
                // break if partial and nothing more
                System.out.println("Timeout waiting for fragments.");
                break;
            }
        }

        StringBuilder full = new StringBuilder();
        for (String v : parts.values()) full.append(v);
        System.out.println("Reassembled: " + full.toString());
        socket.close();
    }
}
