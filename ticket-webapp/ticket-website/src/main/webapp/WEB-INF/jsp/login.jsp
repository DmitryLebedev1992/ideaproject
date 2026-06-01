<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 24.01.2026
  Time: 14:55
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>--%>
<html>
<head>
    <title>Login</title>
<%--    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">--%>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css?v=<%= System.currentTimeMillis() %>">

    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
</head>
<body>
<jsp:include page="fragments/header.jsp"></jsp:include>

<br>
<form action="${pageContext.request.contextPath}/login" method="post">
    <label for="email">Email:
        <input type="text" name="email" id="email" value="${param.email}" required>
    </label><br>

    <label for="password">Password:
        <input type="password" name="password" id="password" required>
    </label><br>

<button type="submit">Login</button>
<a href="${pageContext.request.contextPath}/registration">
    <button type="button">Register</button>
</a>

    <c:if test="${param.error != null}">
        <div style="color: red">
                <span> Email or password is not correct </span>
<%--            <span> <fmt:message key="page.login.error"/> </span>--%>
        </div>
    </c:if>

</form>

<a href="${pageContext.request.contextPath}/content">← Назад на главную</a> <br>

<%@include file="fragments/footer.jsp" %>
</body>
</html>
