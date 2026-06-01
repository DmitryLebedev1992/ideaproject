<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 22.01.2026
  Time: 21:51
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
    <title>Регистрация пользователя</title>
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="fragments/header.jsp"></jsp:include>
<p>Для регистрации необходимо заполнить все поля: </p>
<form action="${pageContext.request.contextPath}/registration" method="post">

    <label for="name">Имя пользователя:
        <input type="text" name="name" id="name">
    </label> <br>
    <br>
    <label for="birthday">День рождения:
        <input type="date" name="birthday" id="birthday" >
    </label><br>
    <br>
    <label for="emailId">Почта:
        <input type="text" name="email" id="emailId">
    </label><br>
    <br>
    <label for="passwordId">Пароль:
        <input type="password" name="password" id="passwordId">
    </label><br>
    <br>
    <select name="role" id="role">
        <c:forEach var="role" items="${requestScope.roles}">
            <option value="${role}">${role}</option>
        </c:forEach>
    </select><br>
    <br>
    <c:forEach var="gender" items="${requestScope.genders}">
        <input type="radio" name="gender" value="${gender}"> ${gender}
        <br>
    </c:forEach>
    <br>
    <button type="submit">Нажмите что бы зарегистрироваться</button>

    <c:if test="${not empty requestScope.errors}">
        <div>
<c:forEach var="error" items="${requestScope.errors}">
    <span>
        ${error.message}
    </span>
</c:forEach>
        </div>
    </c:if>

</form>

<a href="${pageContext.request.contextPath}/content">← Назад на главную</a> <br>
<jsp:include page="fragments/footer.jsp"></jsp:include>
</body>
</html>
