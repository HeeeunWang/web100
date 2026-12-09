import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/status")
public class StatusServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        ServletContext ctx = getServletContext();
        response.setContentType("text/plain; chatset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("앱 시작 시각 = " + ctx.getAttribute("startedAt"));
        out.println("현재 세션 수 = " + ctx.getAttribute("activeSessions"));
    }
}
