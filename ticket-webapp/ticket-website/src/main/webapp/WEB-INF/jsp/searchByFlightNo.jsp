<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%--
  Created by IntelliJ IDEA.
  User: Дмтрий
  Date: 23.12.2025
  Time: 21:40
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Результаты поиска по номеру полета:</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="icon" type="image/png" sizes="310x195" href="${pageContext.request.contextPath}/ms-icon-310x195.png">
</head>
<body>

<jsp:include page="fragments/header.jsp"></jsp:include>

<main>

    <c:if test="${not empty requestScope.flightsByNo}">
        <!-- Если список нормальный, то вывожу его -->
        <ul>
            <c:forEach var="item" items="${requestScope.flightsByNo}">
                <li>
                    <a href="${pageContext.request.contextPath}/tickets?flightId=${item.id}">
                        <c:set var="parts" value="${fn:split(item.description, '!')}"/>
                        <span title="Номер рейса">${fn:trim(parts[0])}</span> -
                        <span title="Дата вылета">${fn:trim(parts[1])}</span> -
                        <span title="Аэропорт вылета">${fn:trim(parts[2])}</span> -
                        <span title="Дата прилёта">${fn:trim(parts[3])}</span> -
                        <span title="Аэропорт прилёта">${fn:trim(parts[4])}</span> -
                        <span title="ID самолёта">${fn:trim(parts[5])}</span> -
                        <span title="Статус рейса">${fn:trim(parts[6])}</span>
                    </a>
                </li>
            </c:forEach>
        </ul>
    </c:if>
    <c:if test="${empty requestScope.flightsByNo}">
        <!-- Если список пустой, то вывожу эту надпись -->
        <p>No items found.</p>
    </c:if>

<%--    // это нужно было для отладки, когда список выводился не корректно--%>

<%--    <c:forEach var="item" items="${requestScope.flightsByNo}">--%>
<%--        <p>DEBUG: Full description = ${item.description}</p>--%>
<%--        <c:set var="parts" value="${fn:split(item.description, ' ::: ')}"/>--%>
<%--        <p>DEBUG: Number of parts = ${fn:length(parts)}</p>--%>
<%--        ...--%>
<%--    </c:forEach>--%>

</main>

<jsp:include page="fragments/footer.jsp"></jsp:include>

</body>
</html>
