import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet ("/target")
public class TargetServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("TargetServlet 실행");
        out.println("getRequestURI() = " + request.getRequestURI());
        out.println("파라미터 from =" + request.getParameter("from"));
        out.println("request 속성 msg = " + request.getAttribute("msg"));  
        out.println("원래 요청 URI(forward) = " + request.getAttribute("jakarta.servlet.forward.request_uri"));
    }
}
