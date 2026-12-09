import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionCountListener implements HttpSessionListener{
    @Override
    public void sessionCreated(HttpSessionEvent event){
        int n = counter(event).incrementAndGet();
        System.out.println("[listener] 세션 생성 → 현재 " + n + "개");
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event){
        int n = counter(event).decrementAndGet();
        System.out.println("[listener] 세션 소멸 → 현재 " + n + "개");
    }

    private AtomicInteger counter(HttpSessionEvent event){
        return (AtomicInteger) event.getSession().getServletContext().getAttribute("activeSessions");
    }
}
