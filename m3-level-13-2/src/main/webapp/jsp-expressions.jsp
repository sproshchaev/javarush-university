<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Скриплеты и выражения</title>
</head>
<body>
<%
    int result = 2 * 5;
    String method = request.getMethod();
%>
<%-- Этот комментарий видит контейнер JSP. --%>
<!-- В HTML-комментарии выражение вычислилось: <%= result %>. -->
<p>Скриплет: <% out.print(result); %></p>
<p>Выражение: <%= result %></p>
<p>Метод запроса: <%= method %></p>
</body>
</html>
