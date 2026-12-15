<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%
    String createTitle = request.getParameter("createTitle");
    String createAuthor = request.getParameter("createAuthor");
    String createPublisher = request.getParameter("createPublisher");
    String createPrice = (String) request.getAttribute("createPrice");
    if(createPrice==null){
        createPrice = request.getParameter("createPrice");
    }
    String createDescription = request.getParameter("createDescription");
%>
<jsp:include page="/WEB-INF/views/layout/header.jsp">
    <jsp:param name="title" value="GreenArts Library"/>
    <jsp:param name="headerTitle" value="도서 등록 페이지"/>
</jsp:include>
<c:if test="${not empty errMsg}">
    <div class="error-message">
        ${errMsg}
    </div>
</c:if>
<form action="<c:url value='/books/new-cover'/>" method="post" enctype="multipart/form-data">
    <p>
        <label>도서명*</label>
        <input name="createTitle" value="<%= createTitle == null ? "" : createTitle.trim() %>" placeholder="도서명">
    </p>
    <p>
        <label>저자*</label>
        <input name="createAuthor" value="<%= createAuthor == null ? "" : createAuthor.trim() %>" placeholder="저자">
    </p>
    <p>
        <label>출판사</label>
        <input name="createPublisher" value="<%= createPublisher == null ? "" : createPublisher.trim() %>" placeholder="출판사">
    </p>
    <p>
        <label>가격</label>
        <input name="createPrice" value="<%= createPrice == null ? "" : createPrice.trim() %>" placeholder="가격">
    </p>
    <p>
        <label>설명</label>
        <input name="createDescription" value="<%= createDescription == null ? "" : createDescription.trim() %>" placeholder="설명">
    </p>
    <p>
        <label>북커버</label>
        <input type="file" name="coverImage" accept="image/png,image/jpeg,image/jpg">
        (PNG, JPEG, JPG 2MB 이하)
    </p>
    <button type="submit">등록</button>
</form>
<a href="<c:url value='/books'/>">목록으로 돌아가기</a>
<jsp:include page="/WEB-INF/views/layout/footer.jsp"></jsp:include>