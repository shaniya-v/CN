import java.net.*;
import java.nio.charset.StandardCharsets;

public class DNS_FragmentServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket sock = new DatagramSocket(9999);
        System.out.println("DNS Fragment Server on 9999");

        while (true) {
            byte[] buf = new byte[512];
            DatagramPacket p = new DatagramPacket(buf, buf.length);
            sock.receive(p);
            String request = new String(p.getData(), 0, p.getLength(), StandardCharsets.UTF_8).trim();
            System.out.println("Request: " + request + " from " + p.getAddress());
            // format: domain|framesize
            String[] parts = request.split("\\|");
            String domain = parts[0];
            int frameSize = parts.length>1 ? Integer.parseInt(parts[1]) : 50;

            // create a mock DNS response (e.g., "IP: 93.184.216.34; TTL=3600; ...")
            String response = "Response for " + domain + " -> IP: 93.184.216.34; TTL=3600; TYPE=A; SERVER:ns.example.com";
            byte[] respBytes = response.getBytes(StandardCharsets.UTF_8);

            // fragment with headers: seq/total|payload
            int total = (respBytes.length + frameSize - 1) / frameSize;
            for (int seq = 0; seq < total; seq++) {
                int start = seq * frameSize;
                int end = Math.min(respBytes.length, start + frameSize);
                byte[] payload = new byte[end - start];
                System.arraycopy(respBytes, start, payload, 0, end - start);
                String header = seq + "/" + total + "|";
                byte[] send = (header).getBytes(StandardCharsets.UTF_8);
                byte[] out = new byte[send.length + payload.length];
                System.arraycopy(send,0,out,0,send.length);
                System.arraycopy(payload,0,out,send.length,payload.length);
                DatagramPacket sendP = new DatagramPacket(out, out.length, p.getAddress(), p.getPort());
                sock.send(sendP);
                Thread.sleep(20); // small gap
            }
            System.out.println("Sent " + total + " frames to " + p.getAddress());
        }
    }
}
