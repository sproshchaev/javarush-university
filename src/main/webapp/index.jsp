<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <title>Космический квест II. Начало</title>
    </head>

    <body>

        <h2>Пролог</h2>
        <p>Предистория...</p>

        <p>Как ваше имя?</p>

        <form action="start" method="post">
            <label for="playerName">"Представьтесь, командир:"</label><br>
            <input type="text" id="playerName" name="playerName"
                   placeholder="Введите ваше имя" required
                   value="${sessionScope.playerName != null ? sessionScope.playerName : ''}"><br><br>
            <button type="submit">Начать приключение</button>
        </form>

    </body>


</html>
