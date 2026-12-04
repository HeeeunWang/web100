package com.web100.day03;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/** name 파라미터를 읽어 인사말을 만든다. GET과 POST를 모두 받는다. */
@WebServlet("/greet")
public class GreetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        reply(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");   // POST 본문의 한글: getParameter 전에 지정
        reply(request, response);
    }

    private void reply(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        if (name == null || name.isBlank()) {
            name = "손님";
        }

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>Greet</title></head><body>");
        out.println("<h1>" + escape(name) + "님, 반갑습니다.</h1>");
        out.println("<p>요청 메서드: " + request.getMethod() + "</p>");
        out.println("<p><a href=\"form.html\">폼으로 돌아가기</a></p>");
        out.println("</body></html>");
    }

    /** 사용자가 입력한 값을 HTML에 넣기 전에 특수 문자를 바꾼다 (3일차에서 자세히). */
    private static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
}
