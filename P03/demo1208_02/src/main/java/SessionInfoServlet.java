import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet ("/session/info")
public class SessionInfoServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        HttpSession session = request.getSession();
        String timeout = request.getParameter("timeout");
        if(timeout!=null){
            session.setMaxInactiveInterval(Integer.parseInt(timeout));
        }

        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("isNew()                  = " + session.isNew());
        out.println("getId()                  = " + session.getId());
        out.println("getMaxInactiveInterval() = " + session.getMaxInactiveInterval() + "초");
        out.println("loginUser 속성            = " + session.getAttribute("loginUser"));
    }
}
