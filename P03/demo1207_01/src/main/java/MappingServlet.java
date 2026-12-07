import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet (urlPatterns = {"/shop/cart", "/shop/*", "*.do"})
public class MappingServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        HttpServletMapping m = request.getHttpServletMapping();
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("requestURI = " + request.getRequestURI());
        out.println("contextPath = " + request.getContextPath());
        out.println("servletPath = " + request.getServletPath());
        out.println("pathInfo = " + request.getPathInfo());
        out.println("일치 방식 = " + m.getMappingMatch()+ " (" +m.getPattern()+")");
    }
}
