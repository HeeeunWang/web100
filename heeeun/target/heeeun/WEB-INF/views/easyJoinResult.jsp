<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String userName = request.getParameter("userName");
    String userEmail = request.getParameter("userEmail");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8"><title>회원가입 완료</title>
    </head>
    <body>
        <h1>회원가입을 환영합니다</h1>
        <p>이름: <%= userName == null ? "" : userName %></p>
        <p>이메일: <%= userEmail == null ? "" : userEmail %></p>
    </body>
</html>