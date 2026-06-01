<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%--<%@ page isELIgnored="false" %>--%>
<%--<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>--%>
<%--<html>--%>
<head>
    <title>Main page</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
    <style>
        body {
            background-image: url('${pageContext.request.contextPath}/images/1999300-Rumi-Quote-Only-from-the-heart-can-you-touch-the-sky.jpg');
            background-size: cover;
            background-position: center;
            background-attachment: fixed;
            background-repeat: no-repeat;
        }
    </style>

</head>
<body>
<jsp:include page="fragments/header.jsp"></jsp:include>
<main>

    <h1>Воспользуйтесь поиском для получения данных::</h1>

    <%--     старая форма поиска рейса по номеру рейса. Заменил на форму ниже--%>
    <%--<form method="get" action="${pageContext.request.contextPath}/searchByFlightNo">--%>
    <%--<label for="flightNo">Поиск рейса по номеру</label>--%>
    <%--    <input type="text" id="flightNo" name="flightNo"--%>
    <%--           value="${param.flightNo}" placeholder="Введите номер рейса">--%>
    <%--    <button type="submit">Найти</button>--%>
    <%--    <c:if test="${not empty param.flightNo}">--%>
    <%--        <a href="${pageContext.request.contextPath}/content">Вернуться на главную</a>--%>
    <%--    </c:if>--%>
    <%--</form>--%>

    <form method="get" action="${pageContext.request.contextPath}/searchByFlightNo">
        <label for="flightNo">Выберите номер рейса из списка возможных:</label>
        <select name="flightNo" id="flightNo">
            <option value="">Выберите статус</option>
            <option value="MN3002">MN3002</option>
            <option value="BC2801">BC2801</option>
            <option value="TR3103">TR3103</option>
            <option value="CV9827">CV9827</option>
            <option value="QS8712">QS8712</option>
        </select>
        <button type="submit">Найти рейсы</button>
    </form>

    <form method="get" action="${pageContext.request.contextPath}/searchByNamePassenger">
        <label for="name">Поиск информации о пассажире по имени или фамилии:</label>
        <input type="text" id="name" name="name"
               value="${param.name}" placeholder="Введите имя или фамилию пассажира">
        <button type="submit">Найти</button>
        <c:if test="${not empty param.name}">
            <a href="${pageContext.request.contextPath}/content">Вернуться на главную</a>
        </c:if>
    </form>

    <%--    <form method="get" action="${pageContext.request.contextPath}/searchFlightsByStatus">--%>
    <%--        <label for="name">Поиск рейса по статусу:</label>--%>
    <%--        <input type="text" id="status" name="status"--%>
    <%--               value="${param.name}" placeholder="Введите статус рейса">--%>
    <%--        <button type="submit">Найти</button>--%>
    <%--        <c:if test="${not empty param.name}">--%>
    <%--            <a href="${pageContext.request.contextPath}/content">Вернуться на главную</a>--%>
    <%--        </c:if>--%>
    <%--    </form>--%>

    <form method="get" action="${pageContext.request.contextPath}/searchFlightsByStatus">
        <label for="status">Выберите статус рейса:</label>
        <select name="status" id="status">
            <option value="">Выберите статус</option>
            <option value="ARRIVED">Прибыл</option>
            <option value="DEPARTED">Вылетел</option>
            <option value="CANCELLED">Отменён</option>
            <option value="SCHEDULED">Запланирован</option>
            <option value="EXPECTED">Ожидается</option>
        </select>
        <button type="submit">Найти рейсы</button>
    </form>

    <a href="${pageContext.request.contextPath}/buyticket">← Для оформления билета перейдите сюда</a> <br>




</main>
<%@include file="fragments/footer.jsp" %>

</body>
</html>


<%--<c:if test="${not empty requestScope.flights}">--%>
<%--    <!-- Code to display the list items if it is not empty -->--%>
<%--    <ul>--%>
<%--        <c:forEach var="item" items="${requestScope.flights}">--%>
<%--            <li>--%>
<%--                <a href="${pageContext.request.contextPath}/tickets?flightId=${item.id}">--%>
<%--                    <c:set var="parts" value="${fn:split(item.description, ' - ')}"/>--%>
<%--                    <span title="Аэропорт вылета">${parts[0]}</span> ---%>
<%--                    <span title="Аэропорт прилёта">${parts[1]}</span> ---%>
<%--                    <span title="Статус рейса">${parts[2]}</span>--%>
<%--&lt;%&ndash;                ${item.description}&ndash;%&gt;--%>
<%--                </a>--%>
<%--            </li>--%>
<%--        </c:forEach>--%>
<%--    </ul>--%>
<%--</c:if>--%>
<%--<c:if test="${empty requestScope.flights}">--%>
<%--    <!-- Code to display a message if the list is empty or null -->--%>
<%--    <p>No items found.</p>--%>
<%--</c:if>--%>