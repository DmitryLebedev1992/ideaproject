<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 22.12.2025
  Time: 20:57
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Результаты поиска по имени</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
</head>
<body>

<jsp:include page="fragments/header.jsp"/>

<main>
    <h1>Результаты поиска по имени</h1>

    <c:if test="${not empty requestScope.listbynames}">
        <ul>
            <c:forEach var="item" items="${requestScope.listbynames}">
                <li>
                    Пассажир: ${item.passenger_name} <br>
                    Номер пассажира: ${item.passenger_no}<br>
                    Место: ${item.seat_no}<br>
                    Рейс ID: ${item.flight_id}<br>
                    Стоимость: ${item.cost}
                </li>
            </c:forEach>
        </ul>
    </c:if>

    <c:if test="${empty requestScope.listbynames}">
        <p>Билеты не найдены.</p>
    </c:if>

    <a href="${pageContext.request.contextPath}/content">← Назад на главную</a>

</main>
<jsp:include page="fragments/footer.jsp"/>
</body>
</html>
