import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

// 포스트 방식 (헤더 사용)
public class RawHttpClient {
    public static void main(String[] args) throws Exception {
        String host = args.length > 0 ? args[0] : "127.0.0.1";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 8000;
        String path = args.length > 2 ? args[2] : "/index.html";

        String request = "GET " + path + " HTTP/1.1\r\n"
                + "Host: " + host + ":" + port + "\r\n"
                + "User-Agent: RawHttpClient\r\n"
                + "Connection: close\r\n"
                + "\r\n";

        try (Socket socket = new Socket(host, port)) {
            OutputStream out = socket.getOutputStream();
            out.write(request.getBytes(StandardCharsets.US_ASCII));
            out.flush();

            InputStream in = socket.getInputStream();
            byte[] response = in.readAllBytes();
            int headerEnd = indexOfBlankLine(response);

            System.out.println("===== 보낸 요청 =====");
            System.out.print(request);
            System.out.println("===== 받은 응답 (헤더) =====");
            System.out.println(new String(response, 0, headerEnd, StandardCharsets.US_ASCII));
            System.out.println("===== 받은 응답 (본문) =====");
            System.out.println((response.length - headerEnd - 4) + " 바이트");
        }
    }

    static int indexOfBlankLine(byte[] data) {
        for (int i = 0; i + 3 < data.length; i++) {
            if (data[i] == '\r' && data[i + 1] == '\n' && data[i + 2] == '\r' && data[i + 3] == '\n') {
                return i;
            }
        }
        return data.length;
    }
}
