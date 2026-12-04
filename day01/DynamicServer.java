import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

// url이용 > get 방식
public class DynamicServer {
    private static final AtomicInteger COUNT = new AtomicInteger();
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8081;
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/", DynamicServer::home);
        server.createContext("/time", DynamicServer::time);
        server.createContext("/hello", DynamicServer::hello);
        server.start();
        System.out.println("동적 서버 시작 : http://127.0.0.1:" + port + "/");
    }

    static void home(HttpExchange exchange) throws IOException {
        log(exchange);
        String path = exchange.getRequestURI().getPath();
        if (!path.equals("/")) {
            send(exchange, 404, "text/plain; charset=UTF-8", "Not Found: " + path + "\n");
            return;
        }
        String html = "<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\">"
                + "<title>동적 페이지</title></head><body>"
                + "<h1>서버가 만든 페이지</h1>"
                + "<p>서버 시각 : " + LocalTime.now().format(TIME) + "</p>"
                + "<p>요청 번호 : " + COUNT.incrementAndGet() + "</p>"
                + "<p><a href=\"/time\">/time</a> | <a href=\"/hello?name=Kim\">/hello?name=Kim</a></p>"
                + "</body></html>";
        send(exchange, 200, "text/html; charset=UTF-8", html);
    }

    static void time(HttpExchange exchange) throws IOException {
        log(exchange);
        String body = "time=" + LocalTime.now().format(TIME) + ", request=" + COUNT.incrementAndGet() + "\n";
        send(exchange, 200, "text/plain; charset=UTF-8", body);
    }

    static void hello(HttpExchange exchange) throws IOException {
        log(exchange);
        String name = "guest";
        String query = exchange.getRequestURI().getRawQuery();
        if (query != null) {
            for (String pair : query.split("&")) {
                String[] kv = pair.split("=", 2);
                if (kv[0].equals("name") && kv.length == 2) {
                    name = URLDecoder.decode(kv[1], StandardCharsets.UTF_8);
                }
            }
        }
        send(exchange, 200, "text/plain; charset=UTF-8", "Hello, " + name + "!\n");
    }

    static void log(HttpExchange exchange) {
        System.out.println("[요청] " + exchange.getRequestMethod() + " " + exchange.getRequestURI()
                + "  (클라이언트 " + exchange.getRemoteAddress().getAddress().getHostAddress()
                + ":" + exchange.getRemoteAddress().getPort() + ")");
    }

    static void send(HttpExchange exchange, int status, String contentType, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }
}
