<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.time.LocalTime, java.time.format.DateTimeFormatter" %>
<!DOCTYPE html>
<html lang="ko">
    <head><meta charset="UTF-8"><title>첫 JSP</title></head>
    <body>
        <h1>안녕하세요, JSP!</h1>
        <p>지금 서버 시각: <%= LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) %></p>
        <p>요청 메서드: <%= request.getMethod() %></p>
    </body>
</html>