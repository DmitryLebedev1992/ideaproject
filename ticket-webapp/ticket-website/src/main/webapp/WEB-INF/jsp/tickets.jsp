<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
    <title>Tickets</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
</head>
<body>
<%@include file="fragments/header.jsp"%>
<main>
    <h1>Купленные билеты:</h1>
<c:if test="${not empty requestScope.tickets}">
    <ul>
        <c:forEach var="ticket" items="${requestScope.tickets}">
            <li>${fn:toLowerCase(ticket.seatNo)}</li>
        </c:forEach>
    </ul>
</c:if>
</main>
<%@include file="fragments/footer.jsp"%>
</body>
</html>
