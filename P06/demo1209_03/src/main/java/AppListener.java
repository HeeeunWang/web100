import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener{
    @Override
    public void contextInitialized(ServletContextEvent event){
        ServletContext ctx = event.getServletContext();
        Path dir = Path.of(ctx.getInitParameter("uploadDir"));
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            throw new UncheckedIOException("업로드 폴더를 만들 수 없습니다: " + dir, e);
        }
        ctx.setAttribute("fileStore", new FileStore(dir));
        // ctx.setAttribute("memoStore", new MemoStore());
    }
}
