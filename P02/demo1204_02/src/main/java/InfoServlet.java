import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class InfoServlet extends HttpServlet{
    @Override 
    public void init() throws ServletException{
        System.out.println("[info] init() 호출 - load-on-startup으로 배포할 때 생성");
    }

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        HttpServletMapping m = request.getHttpServletMapping();
        response.setContentType("text/plain; sharset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("서블릿 이름 : " + getServletName());
        out.println("매핑 패턴 : " + m.getPattern());
        out.println("요청 URI : " + request.getRequestURI());
    }
}
