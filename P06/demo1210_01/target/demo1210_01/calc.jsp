<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="/WEB-INF/views/calcError.jsp" %>
<%
    int a = Integer.parseInt(request.getParameter("a"));
    int b = Integer.parseInt(request.getParameter("b"));
%>
<!DOCTYPE html>
<html lang="ko">
    <head><meta charset="UTF-8"><title>나눗셈</title></head>
    <body>
        <p><%= a %> / <%= b %> = <%= a/b %></p>
    </body>
</html>