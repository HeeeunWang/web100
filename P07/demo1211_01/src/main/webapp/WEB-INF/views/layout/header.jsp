<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta chatset="UTF-8">
        <title><c:out value="${param.title}" /> - WEB100 게시판</title>
        <style>
            body{font-family: "Malgun Gothic", sans-serif; margin: 24px;}
            table{border-collapse: collapse;} th, td{border: 1px solid #ccd; padding: 4px 8px;}
            .notice{color: #b45309; font-weight: bold;}
        </style>
    </head>
    <body>
        <header>
            <a herf="<c:url value='/board/list'/>">WEB100 게시판</a> | <c:out value="$sessionScope.loginName" default="손님" /> 님
        </header>
        <hr>