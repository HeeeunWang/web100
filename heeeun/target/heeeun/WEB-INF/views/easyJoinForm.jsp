<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String userName = request.getParameter("userName");
    String userEmail = request.getParameter("userEmail");
%>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8"><title>회원가입</title>
    </head>
    <body>
        <h1>회원가입 폼</h1>
        <% if (userName=="") { %>
        <p>이름을 입력하세요.</p>
        <% } %>
        <% if (userEmail=="") { %>
        <p>올바른 이메일을 입력하세요.</p>
        <% } %>
        <form action="<%= application.getContextPath() %>/easy-join" method="post">
            <p>이름 <input name="userName" value="<%= userName == null ? "" : userName %>"> </p>
            <p>이메일 <input name="userEmail" value="<%= userEmail == null ? "" : userEmail %>"> </p>
            <button type="submit">가입</button>
        </form>
    </body>
</html>
