<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String action = request.getParameter("action");
    request.setAttribute("fromMain", Boolean.TRUE);
    if ("redirect".equals(action)) {
        response.sendRedirect(request.getContextPath() + "/contacts.jsp");
        return;
    }
    if ("forward".equals(action)) {
%>
<jsp:forward page="contacts.jsp"/>
<%
    }
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Переходы JSP</title>
</head>
<body>
<%@ include file="header.jsp" %>
<h2>Примеры переадресации</h2>
<p><a href="main.jsp?action=forward">Forward на контакты</a></p>
<p><a href="main.jsp?action=redirect">Redirect на контакты</a></p>
</body>
</html>
