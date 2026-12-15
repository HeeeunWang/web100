<%@ page contentType="text/html; charset=UTF-8" %>
<%! 
    private int pageCount = 0;
    private String twice(String s){
        return s + s;
    }
%>
<% 
    pageCount++; 
    int localCount = 0;
    localCount++;
%>
<!DOCTYPE html>
<html lang="ko">
    <head><meta charset="UTF-8"><title>스크립트 요소</title></head>
    <body>
        <%-- JSP 주석: 응답에 나가지 않는다 --%>
        <!-- HTML 주석: 응답에 그대로 나강다 -->
        <p>선언부 필드 pageCount = <%= pageCount %></p>
        <p>스크립트릿 지역 변수 localCount = <%= localCount %></p>
        <p>선언부 메서드 twice("하") = <%= twice("하") %></p>
    </body>
</html>