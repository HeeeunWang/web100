import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet (urlPatterns = {"/kor", "/kor-euckr"})
public class KorServlet extends HttpServlet{
    @Override 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String charset = request.getServletPath().equals("/kor-euckr") ? "EUC-KR" : "UTF-8";
        request.setCharacterEncoding(charset);
        String name = request.getParameter("name");

        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("해석한 인코딩: "+ charset);
        out.println("name : "+ name);
        out.println("글자 수 : "+ (name == null ? 0: name.length()));
    }
}
