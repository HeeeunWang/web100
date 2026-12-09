import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet ("/page")
public class PageServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>include</title></head><body>");
        request.getRequestDispatcher("/part/header").include(request, response);
        out.println("<main><h1>본문</h1><p>머리말과 꼬리말은 include로 넣었습니다.</p></main>");
        out.println("<a href=\"order\">주문으로</a>");
        request.getRequestDispatcher("/part/footer").include(request, response);
        out.println("</body></html>");
    }
}
