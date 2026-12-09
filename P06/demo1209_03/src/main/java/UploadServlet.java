import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/upload")
@MultipartConfig(fileSizeThreshold = 1024*1024, maxFileSize = 2*1024*1024, maxRequestSize = 5*1024*1024)
public class UploadServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        render(response, "");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        Part part;
        String title;
        try {
            title = request.getParameter("title");
            part = request.getPart("image");
        } catch (IllegalStateException e) {
            response.setStatus(HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
            render(response, "파일은 2MB 이하만 올릴 수 있습니다.");
            return;
        }
        if(part==null|| part.getSize()==0){
            render(response, "이미지 파일을 선택하세요.");
            return;
        }
        String ext = imageExtension(part);
        if(ext==null){
            render(response, "PNG 또는 JPG 이미지만 올릴 수 있습니다.");
            return;
        }

        FileStore store = FileStore.of(getServletContext());
        String storedName = UUID.randomUUID()+ext;
        try(InputStream in = part.getInputStream()){
            Files.copy(in, store.dir().resolve(storedName));
        }
        String original = part.getSubmittedFileName();
        original = original.substring(Math.max(original.lastIndexOf('/'), original.lastIndexOf('\\')) + 1);
        store.add(new UploadedFile(storedName, original, title == null ? "" : title.trim(), part.getSize()));
        response.sendRedirect(request.getContextPath() + "/files");
    }
    
    private String imageExtension(Part part) throws IOException {
        byte[] head = new byte[8];
        int n;
        try (InputStream in = part.getInputStream()) {
            n = in.readNBytes(head, 0, 8);
        }
        if (n >= 8 && head[0] == (byte) 0x89 && head[1] == 'P' && head[2] == 'N' && head[3] == 'G') {
            return ".png";
        }
        if (n >= 3 && head[0] == (byte) 0xFF && head[1] == (byte) 0xD8 && head[2] == (byte) 0xFF) {
            return ".jpg";
        }
        return null;
    }

    private void render(HttpServletResponse response, String msg) throws IOException{
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>이미지 올리기</title></head><body>");
        out.println("<h1>이미지 올리기</h1>");
        out.println("<p class=\"msg\">"+Html.escape(msg)+"</p>");
        out.println("<form action=\"upload\" method=\"post\" enctype=\"multipart/form-data\">");
        out.println("<p>제목 <input name=\"title\"></p>");
        out.println("<p>파일 <input type=\"file\" name=\"image\" accept=\"image/png,image/jpeg\"> (PNG · JPG, 2MB 이하)</p>");
        out.println("<p><button type=\"submit\">올리기</button></p></form>");
        out.println("<p><a href=\"files\">올린 이미지 보기</a></p></body></html>");
    }
}
