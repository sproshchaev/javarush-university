<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>JSTL Core</title>
</head>
<body>
<h2>Минимальный JSTL</h2>
<c:choose>
    <c:when test="${empty param.name}">
        <p>Привет, гость!</p>
    </c:when>
    <c:otherwise>
        <p>Привет, <c:out value="${param.name}"/>!</p>
    </c:otherwise>
</c:choose>
<c:set var="names" value="Иван,Мария"/>
<ul>
    <c:forEach items="${names}" var="name">
        <li><c:out value="${name}"/></li>
    </c:forEach>
</ul>
</body>
</html>
