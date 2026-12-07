import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>Hello</title></head><body>");
        out.println("<h1>안녕하세요, 서블릿!</h1>");
        out.println("<p>요청 URI: " + request.getRequestURI() + "</p>");
        out.println("</body></html>");
    }
}
