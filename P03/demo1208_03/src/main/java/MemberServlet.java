import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet (urlPatterns = {"/member/mypage", "/member/order"})
public class MemberServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        LoginUser user = (LoginUser) request.getSession().getAttribute("loginUser");
        String title = request.getServletPath().endsWith("orders") ? "주문 내역" : "마이페이지";
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<h1>" + title + "</h1>");
        out.println("<p>" + Html.escape(user.getName()) + "님의 " + title + "입니다.</p>");
        out.println("<form action=\"" + request.getContextPath() + "/logout\" method=\"post\"><button>로그아웃</button></form>");
    }
}
