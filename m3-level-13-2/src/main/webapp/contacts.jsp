<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Контакты</title>
</head>
<body>
<%@ include file="header.jsp" %>
<h2>Страница контактов</h2>
<p>email: info@example.com</p>
<p>Запрос: <%= request.getAttribute("fromMain") != null
        ? "тот же запрос" : "новый запрос" %></p>
</body>
</html>
