<%@ page contentType="text/plain; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    pageContext.setAttribute("where", "page 스코프");
    request.setAttribute("where", "request 스코프");
%>
request.getMethod()             = <%= request.getMethod() %>
request.getParameter("name")    = <%= request.getParameter("name") %>
session.isNew()                 = <%= session.isNew() %>
application.getContextPath()    = <%= application.getContextPath() %>
config.getServletName()         = <%= config.getServletName() %>
pageContext.getAttribute(...)   = <%= pageContext.getAttribute("where") %>
pageContext.findAttribute(...)  = <%= pageContext.findAttribute("where") %>
request.getAttribute(...)       = <%= request.getAttribute("where") %>
response.getContentType()       = <%= response.getContentType() %>
page == this                    = <%= page == this %>