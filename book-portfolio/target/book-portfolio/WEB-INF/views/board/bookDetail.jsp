<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="GreenArts Library"/>
    <jsp:param name="headerTitle" value="도서 상세 페이지"/>
</jsp:include>
<h2>도서 상세 페이지</h2>
<c:if test="${empty book}">
    <p style="color:red">미등록 도서번호(id: <%= request.getAttribute("id") %>) 입니다.</p>
</c:if>
<table>
    <tr><td>도서번호</td><td>${book.bookId}</td></tr>
    <tr><td>도서명</td><td>${book.title}</td></tr>
    <tr><td>저자</td><td>${book.author}</td></tr>
    <tr><td>출판사</td><td>${book.publisher}</td></tr>
    <tr><td>가격</td><td><fmt:formatNumber value="${book.price}" pattern="#,##0"/></td></tr>
    <tr><td>설명</td><td>${book.description}</td></tr>
    <tr><td>등록일</td><td>${book.stringCreatedAt}</td></tr>
</table>
<a href="<c:url value='/books'/>">목록으로 돌아가기</a>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"></jsp:include>