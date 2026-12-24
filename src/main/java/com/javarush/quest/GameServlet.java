package com.javarush.quest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();

        // (0) Пример запроса: http://localhost:8080/HelloQuest/game?answer=accept&param2=200
        // (1) Получение параметра из строки запроса
        String answer = req.getParameter("answer");
        // String param2 = req.getParameter("param2"); <- это получение значение второго параметра из строки запроса

        // (2) Валидация полученного параметра
        if (answer == null) {
            req.setAttribute("message", "Выберите вариант!");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }

        // (3) Проверка выбора игрока
        if (answer.equals("accept")) {
            session.setAttribute("result", "Победа! Вы приняли вызов :)");
        } else {
            session.setAttribute("result", "Поражение! Вы отказались :(");
        }

        // (4) Формирование ответа
        resp.sendRedirect(req.getContextPath() + "/result.jsp");

    }



}
