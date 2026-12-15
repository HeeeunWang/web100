<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8">
        <title><c:out value="${param.title}"/> - WEB100 도서관리 시스템</title>
        <style>
            .notice{color: red; font-weight: bold;}
            .error-message {
                color: #d93025;
                background-color: #fce8e6;
                border: 1px solid #f5c2c0;
                padding: 10px;
                margin-bottom: 15px;
                border-radius: 5px;
            }
            .table-bookId{
                text-align: right;
            }
            .table-descr{
                width: auto;
                text-align: left;
            }
            form label {
                display: inline-block;
                width: 80px;
            }
            table td {
                text-align: center;
                width: 100px;
            }
            table th {
                text-align: center;
                width: 100px;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <header><c:out value="${param.headerTitle}"/></header>
        <hr>
    