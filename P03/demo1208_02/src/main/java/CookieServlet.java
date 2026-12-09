import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet ("/cookie/*")
public class CookieServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String action = request.getPathInfo() == null ? "/read" : request.getPathInfo();
        String path = request.getContextPath();
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();

        switch (action) {
            case "/set" -> {
                Cookie theme = new Cookie("theme", "dark");
                theme.setMaxAge(60*60);
                theme.setPath(path);
                theme.setHttpOnly(true);
                theme.setAttribute("SameSite", "Lax");
                response.addCookie(theme);

                Cookie lang = new Cookie("lang", "ko");
                lang.setPath(path);
                response.addCookie(lang);

                Cookie nick = new Cookie("nick", URLEncoder.encode("홍길동", StandardCharsets.UTF_8));
                nick.setMaxAge(60*60);
                nick.setPath(path);
                response.addCookie(nick);
                out.println("쿠키 3개를 보냈습니다: theme, lang, nick");
            }
            case "/delete" -> {
                Cookie theme = new Cookie("theme", "");
                theme.setMaxAge(0);
                theme.setPath(path);
                response.addCookie(theme);
                out.println("theme 쿠키 삭제를 요청했습니다.");
            }        
            default -> {
                Cookie[] cookies = request.getCookies();
                if(cookies == null){
                    out.println("받은 쿠키가 없습니다.");
                    return;
                }
                for (Cookie c: cookies){
                    String value = c.getName().equals("nick") ? URLDecoder.decode(c.getValue(), StandardCharsets.UTF_8):c.getValue();
                    out.println(c.getName() + " = " + value);
                }
            }
        }
    }
}
