# Модуль 3. Уровень 13. JSP и JSTL

**Сергей Прощаев**

[![Website](https://img.shields.io/badge/prosoft.pages.dev-blue?logo=googlechrome&logoColor=white)](https://prosoft.pages.dev)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-sproshchaev-0A66C2)](https://www.linkedin.com/in/sproshchaev/)
[![Habr](https://img.shields.io/badge/Habr-sproshchaev-65A3BE?logo=habr&logoColor=white)](https://habr.com/ru/users/sproshchaev/)

---

Пять готовых примеров к вебинару JavaRush University. Сначала посмотрим, откуда в HTTP-ответе берется число 10, затем пройдем два перехода на одну страницу. В конце откроем JavaBean, JSTL и собственный тег JSP.

## Запуск

Понадобятся JDK 11, Maven 3 и свободный порт 8080. На macOS выполните из корня репозитория.

```bash
cd m3-level-13-2
export JAVA_HOME="$(/usr/libexec/java_home -v 11)"
mvn -v
mvn clean package
mvn tomcat7:run
```

Оставьте Tomcat запущенным на весь показ. Запросы ниже выполняются во второй вкладке терминала. Страницы можно открывать и в браузере.

## Порядок показа

| Что открываем в коде | Что показать |
| --- | --- |
| [index.html](src/main/webapp/index.html), [HelloWorldServlet.java](src/main/java/com/javarush/servlets/HelloWorldServlet.java) | Готовый HTML-файл и HTML, который сформировал `doGet()`. |
| [jsp-expressions.jsp](src/main/webapp/jsp-expressions.jsp) | Скриплет и выражение выводят 10. В исходнике ответа остался HTML-комментарий с результатом вычисления. |
| [header.jsp](src/main/webapp/header.jsp), [contacts.jsp](src/main/webapp/contacts.jsp), [main.jsp](src/main/webapp/main.jsp) | Один фрагмент шапки на двух страницах. `forward` передает тот же запрос, редирект возвращает 302. |
| [ProductBean.java](src/main/java/com/javarush/beans/ProductBean.java), [user-bean-demo.jsp](src/main/webapp/user-bean-demo.jsp) | `useBean` создает объект, `setProperty` заполняет свойства, `getProperty` показывает сумму из `getTotal()`. |
| [jstl-demo.jsp](src/main/webapp/jstl-demo.jsp) | Две ветки приветствия и два элемента списка. В исходнике ответа `c:out` выводит амперсанд как `&amp;`. |
| [HelloTag.java](src/main/java/com/javarush/tags/HelloTag.java), [my-tags.tld](src/main/webapp/WEB-INF/my-tags.tld), [hello-tag-demo.jsp](src/main/webapp/hello-tag-demo.jsp) | Одинаковый URI в JSP и TLD связывает тег `my:hello` с методом `doTag()`. |

## Запросы

Сначала откройте для сравнения статическую страницу и сервлет.

```bash
curl -fsS http://localhost:8080/index.html
curl -fsS http://localhost:8080/hello
```

### 1. Скриплет и выражение

В HTML видны результаты двух способов вывода числа 10 и HTTP-метод `GET`.

```bash
curl -fsS http://localhost:8080/jsp-expressions.jsp
```

### 2. Include, forward и redirect

Первый запрос показывает шапку и две ссылки. Второй возвращает страницу контактов с кодом 200 и текстом `тот же запрос`. Третий возвращает 302 с заголовком `Location`. Четвертый следует по этому адресу и показывает `новый запрос`.

```bash
curl -fsS http://localhost:8080/main.jsp
curl -fsSi 'http://localhost:8080/main.jsp?action=forward'
curl -fsSi 'http://localhost:8080/main.jsp?action=redirect'
curl -fsSL 'http://localhost:8080/main.jsp?action=redirect'
```

### 3. JavaBean

Виден телефон, количество 5 и сумма 5000.0. Область хранения объекта задана как `request`.

```bash
curl -fsS http://localhost:8080/user-bean-demo.jsp
```

### 4. JSTL Core и EL

Первый запрос показывает `Привет, гость!`. Во втором приветствии появляется переданное имя. Список в обоих ответах содержит Ивана и Марию.

```bash
curl -fsS http://localhost:8080/jstl-demo.jsp
curl -fsSG --data-urlencode 'name=Иван & Мария' http://localhost:8080/jstl-demo.jsp
```

### 5. Собственный тег

Страница выводит `Результат: Hello World!`.

```bash
curl -fsS http://localhost:8080/hello-tag-demo.jsp
```
