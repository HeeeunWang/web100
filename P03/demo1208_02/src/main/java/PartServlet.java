import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet ("/part/*")
public class PartServlet extends HttpServlet{
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        PrintWriter out = response.getWriter();
        String part = (String) request.getAttribute("jakarta.servlet.include.path_info");
        if ("/header".equals(part)){
            out.println("<header><b>WEB100 쇼핑</b> | <a href=\"" + request.getContextPath() + "/order\">주문</a></header><hr>");
        } else if("/footer".equals(part)) {
            out.println("<hr><footer>© 2026 WEB100</footer>");
        }
    }
}
