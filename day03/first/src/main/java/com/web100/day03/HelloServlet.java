package com.web100.day03;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** 요청이 올 때마다 서버가 HTML을 새로 만들어 보내는 첫 서블릿. */
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        String now = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"ko\"><head><meta charset=\"UTF-8\"><title>Hello</title></head><body>");
        out.println("<h1>안녕하세요, 서블릿!</h1>");
        out.println("<p>서버 시각: " + now + "</p>");
        out.println("<p>요청 메서드: " + request.getMethod() + "</p>");
        out.println("<p>요청 URI: " + request.getRequestURI() + "</p>");
        out.println("</body></html>");
    }
}
