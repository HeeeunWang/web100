import java.net.URI;
public class UrlPorts {
    public static void main(String[] args) {
        String text = args.length > 0 ? args[0]
        : "https://shop.example.com:8080/board/list?page2&sort=new#comment-3";
        URI uri = URI.create(text);

        int port = uri.getPort();
        String portNote = "";
        if (port == -1){
            port = defaultPort(uri.getScheme());
            portNote = "(생략됨 -> 기본포트)";
        }
        String path = uri.getRawPath() == null || uri.getRawPath().isEmpty() ? "/" : uri.getRawPath();
        String target = uri.getRawQuery() == null ? path : path + "?" + uri.getRawQuery();

        System.out.println("URL         : " + text);
        System.out.println("scheme      : " + uri.getScheme());
        System.out.println("host        : " + uri.getHost());
        System.out.println("port        : " + port + portNote);
        System.out.println("path        : " + path);
        System.out.println("query       : " + uri.getRawQuery());
        System.out.println("fragment    : " + uri.getRawFragment());
        System.out.println("서버로 보내는 요청 대상 : "+ target);
    }
    
    static int defaultPort(String scheme){
        if("http".equalsIgnoreCase(scheme)){
            return 80;
        }
        if("https".equalsIgnoreCase(scheme)){
            return 443;
        }
        return -1;
    }
}
