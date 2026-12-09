import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ConfigServlet extends HttpServlet{
    private String greeting;

    @Override 
    public void init(){
        greeting = getInitParameter("greeting");
    }

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ServletContext ctx = getServletContext();
        ctx.log("ConfigServlet 요청 처리: "+ request.getRequestURI());

        response.setContentType("text/plain; chatset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("init-param greeting    = " + greeting);
        out.println("context-param siteName = " + ctx.getInitParameter("siteName"));
        out.println("display-name           = " + ctx.getServletContextName());
        out.println("context path           = " + ctx.getContextPath());
    }
}
