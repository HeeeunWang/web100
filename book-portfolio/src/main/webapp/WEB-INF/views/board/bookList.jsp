<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ page import="java.util.List, books.Book, books.BookStore" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="GreenArts Library"/>
    <jsp:param name="headerTitle" value="도서 목록 조회"/>
</jsp:include>
<h2>전체 도서 목록</h2>
<c:choose>
    <c:when test="${empty bookStore}">
        <p>등록된 도서 목록이 없습니다.</p>
    </c:when>
    <c:otherwise>
        <c:if test="${not empty sessionScope.successMsg}">
            <script>
                alert("${sessionScope.successMsg}");
            </script>
            <c:remove var="successMsg" scope="session"/>
        </c:if>
        <c:if test="${not empty sessionScope.errMsg}">
            <script>
                alert("${sessionScope.errMsg}");
            </script>
            <c:remove var="errMsg" scope="session"/>
        </c:if>
        <table>
            <tr><th>도서번호</th><th>도서명</th><th>저자</th><th>출판사</th><th>가격</th></tr>
            <c:forEach var="book" items="${bookStore.list()}">
                <tr>
                    <td class="table-bookId">${book.bookId}</td>
                    <td><a href="<c:url value='/books/detail?id=${book.bookId}'/>">${book.title}</a></td>
                    <td>${book.author}</td>
                    <td>${book.publisher}</td>
                    <td><fmt:formatNumber value="${book.price}" pattern="#,##0"/></td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>
<a href="<c:url value='/books/new'/>">신규도서 등록하기</a>
<a href="<c:url value='/books/new-cover'/>">신규도서 등록하기 + 커버</a>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"></jsp:include>