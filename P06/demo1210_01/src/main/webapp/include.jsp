<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8"><title>include 비교</title>
    </head>
    <body>
        <%@ include file = "/WEB-INF/common/header.jspf" %>
        <main>
            <h1>include 비교</h1>
            <p>머리말에서 선언한 변수를 본문에서 사용: siteName = <%= siteName %></p>
        </main>
        <jsp:include page="/WEB-INF/common/footer.jsp">
            <jsp:param name="year" value="2026" />
        </jsp:include>
    </body>
</html>