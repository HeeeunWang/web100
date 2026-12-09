import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/session-test")
public class SessionTestServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        response.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");

        if("invalidate".equals(action)){
            HttpSession session = request.getSession(false);
            if (session != null){
                String id = session.getId();
                session.invalidate();
                out.println("세션 소멸 완료 (ID: "+id+")");
            }else{
                out.println("소멸할 활성 세션이 없습니다.");
            }
            return;
        }
        
        // 기본값 또는 action= create일 경우 세션 생성 조회
        HttpSession session = request.getSession(true);
        out.println("세션 준비 완료");
        out.println("세션 ID: " + session.getId());
        out.println("새로 생성됨 여부(isNew): " + session.isNew());
    }


}
