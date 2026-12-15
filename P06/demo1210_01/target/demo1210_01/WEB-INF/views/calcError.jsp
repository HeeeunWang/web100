<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<% 
    String errorName = exception.getClass().getSimpleName();
%>

<!DOCTYPE html>
<html lang="ko">
    <head><meta charset="UTF-8"><title>계산 오류</title></head>
    <body>
        <h1>계산할 수 없습니다</h1>
        <p>오류 종류: <%= errorName %></p>
        <p>
            <%= 
            errorName.equals("ArithmeticException")
            ? "b는 0이 아니어야 합니다." : "a와 b는 숫자여야 합니다."
            %>
        </p>
        <p>a와 b에 숫자를 넣고, b는 0이 아니어야 합니다.</p>
    </body>
</html>