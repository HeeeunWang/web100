import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet ("/scope")
public class ScopeServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        HttpSession session = request.getSession();
        ServletContext application = getServletContext();

        // ++count
        request.setAttribute("count", next((Integer) request.getAttribute("count")));
        session.setAttribute("count", next((Integer) session.getAttribute("count")));
        application.setAttribute("count", next((Integer) application.getAttribute("count")));

        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("request     count = " + request.getAttribute("count"));
        out.println("session     count = " + session.getAttribute("count"));
        out.println("application count = " + application.getAttribute("count"));
    }

    private Integer next(Integer n){
        return n == null ? 1 : n+1;
    }
}
