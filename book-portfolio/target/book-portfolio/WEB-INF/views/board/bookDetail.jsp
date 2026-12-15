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
<c:if test="${not empty book.savedFilename}">
    <img src="<c:url value='/books/image'/>?name=${book.savedFilename}" width="160" alt="도서표지">
</c:if>
<table>
    <tr><th>도서번호</th><td class="table-descr">${book.bookId}</td></tr>
    <tr><th>도서명</th><td class="table-descr">${book.title}</td></tr>
    <tr><th>저자</th><td class="table-descr">${book.author}</td></tr>
    <tr><th>출판사</th><td class="table-descr">${book.publisher}</td></tr>
    <tr><th>가격</th><td class="table-descr"><fmt:formatNumber value="${book.price}" pattern="#,##0"/></td></tr>
    <tr><th>설명</th><td class="table-descr">${book.description}</td></tr>
    <tr><th>등록일</th><td class="table-descr">${book.stringCreatedAt}</td></tr>
</table>
<a href="<c:url value='/books'/>">목록으로 돌아가기</a>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"></jsp:include>