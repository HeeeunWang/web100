import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/image", "/download"})
public class ImageServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String name = request.getParameter("name"); // FileListServlet에서 herf로 Get형식 url 보낼 때 name파라미터 넣어서 보냄
        FileStore store = FileStore.of(getServletContext());
        UploadedFile f = name == null || !name.matches("[0-9a-f\\-]{36}\\.(png|jpg)") ? null : store.find(name);
        if(f==null){
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        Path path = store.dir().resolve(f.getStoredName());
        response.setContentType(name.endsWith(".png") ? "image/png" : "image/jpeg");
        response.setContentLengthLong(Files.size(path));
        if (request.getServletPath().equals("/download")) {
            String encoded = URLEncoder.encode(f.getOriginalName(), StandardCharsets.UTF_8).replace("+", "%20");
            response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encoded);
        }
        Files.copy(path, response.getOutputStream());
    }
}
