import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener{
    @Override
    public void contextInitialized(ServletContextEvent event){
        ServletContext ctx = event.getServletContext();
        ctx.setAttribute("startedAt", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        ctx.setAttribute("activeSessions", new AtomicInteger());
        System.out.print("[Listener] 앱 시작: "+ ctx.getContextPath());
    }

    @Override
    public void contextDestroyed(ServletContextEvent event){
        System.out.println("[Listener] 앱 종료: "+ event.getServletContext().getContextPath());
    }
}
