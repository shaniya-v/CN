import java.io.*;
import java.net.*;

public class HTTPDownloader {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java HTTPDownloader <host> [path]");
            System.out.println("Example: java HTTPDownloader example.com /");
            return;
        }
        String host = args[0];
        String path = args.length>1 ? args[1] : "/";
        try (Socket s = new Socket(host, 80);
             PrintWriter out = new PrintWriter(s.getOutputStream(), true);
             BufferedInputStream in = new BufferedInputStream(s.getInputStream())) {

            // send basic GET
            out.print("GET " + path + " HTTP/1.0\r\n");
            out.print("Host: " + host + "\r\n");
            out.print("Connection: close\r\n");
            out.print("\r\n");
            out.flush();

            // read response
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int read;
            while ((read = in.read(buf)) != -1) {
                baos.write(buf,0,read);
            }

            byte[] resp = baos.toByteArray();
            String respStr = new String(resp, "ISO-8859-1");
            // separate headers & body
            int idx = respStr.indexOf("\r\n\r\n");
            if (idx != -1) {
                String headers = respStr.substring(0, idx);
                String body = respStr.substring(idx+4);
                System.out.println("----- Response headers -----");
                System.out.println(headers);
                System.out.println("----- Saving body to page.html -----");
                try (FileOutputStream fos = new FileOutputStream("page.html")) {
                    fos.write(body.getBytes("ISO-8859-1"));
                }
            } else {
                System.out.println("No header/body separation; saving raw response.");
                try (FileOutputStream fos = new FileOutputStream("page.raw")) {
                    fos.write(resp);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
