import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/life")
public class LifeCycleServlet extends HttpServlet {
    private int count = 0;

    public LifeCycleServlet(){
        System.out.println("[life] 생성자 호출");
    }

    @Override 
    public void init() throws ServletException {
        System.out.println("[life] init() 호출 - 처음 한 번");
    }

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        count ++;
        String thread = Thread.currentThread().getName();
        System.out.println("[life] doGet() 호출 #" + count + " (" + thread + ")");
        response.setContentType("text/plain; charset=UTF-8");
        response.getWriter().println("doGet 호출 횟수: " + count);
    }
    
    @Override 
    public void destroy(){
        System.out.println("[life] destroy() 호출 — 서블릿 제거 직전");
    }
}
