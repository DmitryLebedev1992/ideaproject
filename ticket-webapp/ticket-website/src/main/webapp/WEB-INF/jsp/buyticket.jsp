<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 13.01.2026
  Time: 20:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Покупка билета</title>
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="fragments/header.jsp"></jsp:include>

<main>
    <p>Для покупки билета вам необходимо:</p>
    <p>1) Заполнить следующие данные:</p>

    <form action="${pageContext.request.contextPath}/buyticket" method="post">

        <label>Введите имя и фамилию пассажира:</label>
        <input type="text" name="passengerName" placeholder="Имя пассажира" required>

        <label>Введите паспортные данные пассажира:</label>
        <input type="text" name="passengerNo" placeholder="Паспорт" required>

        <button type="submit">Сохранить данные</button>
    </form>

        <p>2) Необходимо выбрать нужный вам рейс из имеющего списка и затем на следующей странице выбрать место в
            самолете:</p>
        <p>Обратите внимание → Места можно забронировать только в рейсах со статусом EXPECTED - ожидаемый:</p>

        <c:if test="${not empty requestScope.listflightsbystatusexpected}">
            <ul>
                <c:forEach var="item" items="${requestScope.listflightsbystatusexpected}">
                    <li>
                        <a href="${pageContext.request.contextPath}/chooseseat?flightId=${item.id}">
                        Номер: ${item.id} <br>
                        Номер рейса: ${item.flightNo} <br>
                        Дата вылета: ${item.departureDate} <br>
                        Код аэропорта вылета: ${item.departureAirportCode} <br>
                        Дата прилета: ${item.arrivalDate} <br>
                        Код аэропорта прилета: ${item.arrivalAirportCode} <br>
                        Номер воздушного судна: ${item.aircraftId} <br>
                        Статус рейса: ${item.status.name()}
                        </a>
                    </li>
                </c:forEach>
            </ul>
        </c:if>





    <a href="${pageContext.request.contextPath}/content">← Назад на главную</a> <br>

    <a href="${pageContext.request.contextPath}/chooseseat">→ Ссылка на выбор места(временно)</a>

</main>

<jsp:include page="fragments/footer.jsp"></jsp:include>



</body>
</html>
