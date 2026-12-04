import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class TcpConnect {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "127.0.0.1";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 8000;

        try (Socket socket = new Socket()) {
            long start = System.nanoTime();
            socket.connect(new InetSocketAddress(host, port), 3000);
            long elapsed = (System.nanoTime() - start) / 1_000_000;

            System.out.println("연결 성공 (" + elapsed + " ms)");
            System.out.println("클라이언트 : " + socket.getLocalAddress().getHostAddress() + ":" + socket.getLocalPort());
            System.out.println("서버       : " + socket.getInetAddress().getHostAddress() + ":" + socket.getPort());
        } catch (IOException e) {
            System.out.println("연결 실패 : " + host + ":" + port + " → " + e.getMessage());
        }
    }
}
