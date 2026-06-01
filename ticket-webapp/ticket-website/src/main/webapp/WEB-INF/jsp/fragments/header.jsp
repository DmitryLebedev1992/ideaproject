<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 20.12.2025
  Time: 11:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%--<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

<header>
    <div class="header-left"></div>

    <div class="header-center">
        <p>Наш сайт представляет услуги по поиску информации о пассажирах, билетах и предоставляет все имеющиеся данные.</p>
    </div>

    <div class="header-right">
        <c:if test="${not empty sessionScope.user}">
            <form action="${pageContext.request.contextPath}/logout" method="post" style="display: inline;">
                <button type="submit">Выйти из профиля</button>
            </form>
        </c:if>

        <c:if test="${empty sessionScope.user}">

            <a href="${pageContext.request.contextPath}/login">Login</a>

            <a href="${pageContext.request.contextPath}/registration">Registration</a>

        </c:if>


    </div>
</header>
