import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/files")
public class FileListServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>올린 이미지</title></head><body>");
        out.println("<h1>올린 이미지</h1><ul>");
        for (UploadedFile f : FileStore.of(getServletContext()).list()) {
            String name = Html.escape(f.getStoredName());
            out.println("<li>" + Html.escape(f.getTitle()) + " (" + Html.escape(f.getOriginalName()) 
                + ", " + f.getSize() + " bytes)"+ " <a href=\"download?name=" + name 
                + "\">내려받기</a><br><img src=\"image?name=" + name + "\" width=\"160\" alt=\"\"></li>");
        }
        out.println("</ul><p><a href=\"upload\">더 올리기</a></p></body></html>");
    }
}
