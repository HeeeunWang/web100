<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, Product" %>
<%
    @SuppressWarnings("unchecked")
    List<Product> products = (List<Product>) request.getAttribute("products");
    String q = request.getParameter("q");
%>
<!DOCTYPE html>
<html lang="ko">
    <head><meta charset="UTF-8">상품 목록</head>
    <body>
        <%@ include file = "/WEB-INF/common/header.jspf" %>
        <h1>상품 목록</h1>
        <form action="products" method="get">
            <input name="q" value="<%= q == null ? "" : q %>"><button>검색</button>
        </form>
        <% if (q != null && !q.isBlank()) { %>
        <p>검색어: <%= q %></p>
        <% } %>
        <table border="1">
            <tr><th>번호</th><th>상품명</th><th>가격</th><th>재고</th></tr>
            <% for (Product p : products) { %>
                <tr>
                <td><%= p.getId() %></td>
                <td><%= p.getName() %></td>
                <td><%= String.format("%,d원", p.getPrice()) %></td>
                <td><%= p.getStock() > 0 ? p.getStock() + "개" : "품절" %></td>
                </tr>
            <% } %>
        </table>
        <p>총 <%= products.size() %>개</p>
    </body>
</html>
