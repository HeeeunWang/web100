import java.io.IOException;
import java.io.PrintWriter;
import java.util.UUID;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/error")
public class ErrorServlet extends HttpServlet{
    @Override
    protected  void service(HttpServletRequest request, HttpServletResponse response) throws IOException{
        Integer status = (Integer) request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        Throwable ex = (Throwable) request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
        String uri = (String) request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
        String message = (String) request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
        int code = status == null ? 500 : status;

        String title;
        String detail;
        if (code == 404) {
            title = "페이지를 찾을 수 없습니다";
            detail = "주소를 다시 확인해 주세요.";
        } else if (code == 400) {
            title = "요청을 처리할 수 없습니다";
            detail = message == null ? "입력값을 확인해 주세요." : message;
        } else {
            String errorId = UUID.randomUUID().toString().substring(0, 8);
            getServletContext().log("[오류 " + errorId + "] " + uri, ex);
            title = "일시적인 오류가 발생했습니다";
            detail = "잠시 후 다시 시도해 주세요. 문의 시 오류 번호를 알려 주세요: " + errorId;
        }

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTTYPE html><html lang=\"ko\"><head><meta chatset=\"UTF-8\"><title>오류"+code+"</title></head>");
        out.println("<body><h1>"+code+" - "+title+"</h1>");
        out.println("<p>" + Html.escape(detail) + "</p>");
        out.println("<p><a href=\"" + request.getContextPath() + "/\">처음으로</a></p>");
        out.println("</body></html>");
    }
}
