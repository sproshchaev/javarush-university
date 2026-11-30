<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<jsp:useBean id="product" class="com.javarush.beans.ProductBean" scope="request"/>
<jsp:setProperty name="product" property="name" value="телефон"/>
<jsp:setProperty name="product" property="price" value="1000"/>
<jsp:setProperty name="product" property="quantity" value="5"/>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>JavaBean в JSP</title>
</head>
<body>
<h2>Продукт</h2>
<p>Название: <jsp:getProperty name="product" property="name"/></p>
<p>Количество: <jsp:getProperty name="product" property="quantity"/></p>
<p>Сумма: <jsp:getProperty name="product" property="total"/></p>
</body>
</html>
