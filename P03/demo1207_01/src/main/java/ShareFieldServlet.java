import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet ("/shared")
public class ShareFieldServlet extends HttpServlet{
    private String name;

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        name = request.getParameter("name");
        String local = request.getParameter("name");
        try{
            Thread.sleep(3000); // milisec
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("지역변수 = "+ local + ", 필드 = " + name);
    }
}
