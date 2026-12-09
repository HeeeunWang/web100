import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet ("/login")
public class LoginServlet extends HttpServlet{

    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        render(response, "", request.getParameter("redirect"), "");
    }

    @Override 
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String id = request.getParameter("id");
        String redirect = request.getParameter("redirect");
        LoginUser user = UserStore.authenticate(id, request.getParameter("password"));
        if(user == null){
            render(response, id, redirect, "아이디 또는 비밀번호가 올바르지 않습니다.");
            return;
        }
        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("loginUser", user);
        response.sendRedirect(safeTarget(request, redirect));
    }

    private String safeTarget(HttpServletRequest request, String redirect){
        String ctx = request.getContextPath();
        if(redirect != null && redirect.startsWith(ctx+"/") && !redirect.startsWith("//")){
            return redirect;
        }
        return ctx + "/member/mypage";
    }

    private void render(HttpServletResponse response, String id, String redirect, String msg) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>로그인</title></head><body>");
        out.println("<h1>로그인</h1><p class=\"msg\">" + Html.escape(msg) + "</p>");
        out.println("<form action=\"login\" method=\"post\">");
        out.println("<input type=\"hidden\" name=\"redirect\" value=\"" + Html.escape(redirect) + "\">");
        out.println("<p>아이디 <input name=\"id\" value=\"" + Html.escape(id) + "\"></p>");
        out.println("<p>비밀번호 <input type=\"password\" name=\"password\"></p>");
        out.println("<p><button type=\"submit\">로그인</button></p></form></body></html>");
    }

}
