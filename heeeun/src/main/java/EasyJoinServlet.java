import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/easy-join", "/join/form"})
public class EasyJoinServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
        System.out.println("---------- from doGet Go to /WEB-INF/views/easyJoinForm.jsp ");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        request.setCharacterEncoding("UTF-8");
        String userName = request.getParameter("userName") == null ? "" : request.getParameter("userName").trim() ;
        String userEmail = request.getParameter("userEmail") == null ? "" : request.getParameter("userEmail").trim();
        String errMsg;
        // 이름과 이메일 검증
        if(userName.isBlank()){
            // request.setAttribute("errMsg", "이름을 입력하세요.");
            errMsg = "01 err 이름을 입력하세요.";
        }else if(userEmail.isBlank() || !userEmail.contains("@")){
            // request.setAttribute("errMsg", "올바른 이메일을 입력하세요.");
            errMsg = "02 err 올바른 이메일을 입력하세요.";
        }else{
            // request.setAttribute("errMsg", "");
            errMsg = "";
        } 
        request.setAttribute("errMsg", errMsg);
        String testerrMsg = request.getParameter("errMsg");
        System.out.println("errMsg: "+ testerrMsg);
        // 검증 통과 여부
        if (errMsg==null || errMsg==""){
            request.getRequestDispatcher("/WEB-INF/views/easyJoinResult.jsp").forward(request, response);
            System.out.println("---------- from doPost Go to /WEB-INF/views/easyJoinResult.jsp ");
            // return;
        }else{
            request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
            System.out.println("---------- from doPost Go to /WEB-INF/views/easyJoinForm.jsp ");
        }        
    }
}
