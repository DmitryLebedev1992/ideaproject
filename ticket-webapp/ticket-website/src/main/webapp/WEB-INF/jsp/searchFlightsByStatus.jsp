<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 25.12.2025
  Time: 21:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Результаты поиска по статусу</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
</head>
<body>

<%--<jsp:include page="fragments/header.jsp"></jsp:include>--%>
<jsp:include page="fragments/header.jsp"/>

<main>

    <h1>Результаты поиска по статусу</h1>

    <c:if test="${not empty requestScope.listbystatus}">
        <ul>
            <c:forEach var="item" items="${requestScope.listbystatus}">
                <li>
                   Номер: ${item.id} <br>
                   Номер рейса: ${item.flightNo} <br>
                   Дата вылета: ${item.departureDate} <br>
                   Код аэропорта вылета: ${item.departureAirportCode} <br>
                   Дата прилета: ${item.arrivalDate} <br>
                   Код аэропорта прилета: ${item.arrivalAirportCode} <br>
                   Номер воздушного судна: ${item.aircraftId} <br>
                   Статус рейса: ${item.status.name()}
                </li>
            </c:forEach>
        </ul>
    </c:if>



    <c:if test="${empty requestScope.listbystatus}">
        <p>Билеты не найдены.</p>
    </c:if>

    <a href="${pageContext.request.contextPath}/content">← Назад на главную</a>

</main>
<jsp:include page="fragments/footer.jsp"/>
<%--<jsp:include page="fragments/footer.jsp"></jsp:include>--%>

</body>
</html>
