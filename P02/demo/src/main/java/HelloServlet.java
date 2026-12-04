import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("text/html; charset=UTF-8;");
        String now = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        PrintWriter out = response.getWriter(); // 웹에 프린트해주는 객체
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"ko\">");
        out.println("<head><meta charset=\"UTF-8\"><title>Hello</title></head>");
        out.println("<body>");
        out.println("<h1>안녕하세요, 서블릿!</h1>");
        out.println("<p>서버 시각: "+ now +"</p>");
        out.println("<p>요청 메서드: "+ request.getMethod() +"</p>");
        out.println("<p>요청 URL: "+ request.getRequestURL() +"</p>");
        out.println("</body>");
        out.println("</html>");
    }
}