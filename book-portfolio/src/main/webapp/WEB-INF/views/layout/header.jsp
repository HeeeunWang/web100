<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8">
        <title><c:out value="${param.title}"/> - WEB100 도서관리 시스템</title>
        <style>
            .notice{color: red; font-weight: bold;}
        </style>
    </head>
    <body>
        <header><c:out value="${param.headerTitle}"/></header>
        <hr>
    