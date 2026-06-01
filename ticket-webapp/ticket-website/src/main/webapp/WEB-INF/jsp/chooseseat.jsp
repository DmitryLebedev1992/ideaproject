<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 15.01.2026
  Time: 18:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Выбор места</title>
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="fragments/header.jsp"></jsp:include>

<main>
    <form action="${pageContext.request.contextPath}/chooseseat" method="post">
        <!-- СКРЫТОЕ ПОЛЕ с flightId -->
        <input type="hidden" name="flightId" value="${flight.id}">
        <p>Выбор места на выбранном вами рейсе</p>
        <c:forEach var="seatNumber" items="${requestScope.availableSeats}">
            <label>
                <input type="radio" name="seatNo" value="${seatNumber}" required>
                    ${seatNumber}
            </label>
        </c:forEach>

        <c:if test="${empty requestScope.availableSeats}">
            <p>К сожалению все билеты распроданы</p>
        </c:if>

        <br>
        <button type="submit">Купить билет</button>

    </form>

<a href="${pageContext.request.contextPath}/content">← Назад на главную</a> <br>

<a href="${pageContext.request.contextPath}/buyticket">← Назад на выбор рейса</a>

</main>
<jsp:include page="fragments/footer.jsp"></jsp:include>
</body>
</html>
