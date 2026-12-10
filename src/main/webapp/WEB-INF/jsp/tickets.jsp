<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib tagdir="/WEB-INF/tags" prefix="u"%>
<%@taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="ru_BY"/>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
  <title>Список билетов</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }
    .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
    h1 { color: #333; border-bottom: 3px solid #667eea; padding-bottom: 10px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
    th { background: #667eea; color: white; }
    tr:nth-child(even) { background: #f9f9f9; }
    .button { background: #667eea; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; display: inline-block; margin: 5px; }
    .button-danger { background: #e74c3c; }
    .button-warning { background: #f39c12; }
    .user-info { float: right; font-size: 14px; color: #666; }
    .child { color: #27ae60; }
    .luggage { color: #f39c12; }
  </style>
</head>
<body>
<div class="container">
  <div class="user-info">
    Добро пожаловать, ${sessionScope.user.fullName} (${sessionScope.user.role})
    | <a href="${pageContext.request.contextPath}/logout">Выход</a>
  </div>
  <h1>Список билетов</h1>

  <div>
    <a href="${pageContext.request.contextPath}/wagons" class="button">Вагоны</a>
    <a href="${pageContext.request.contextPath}/tickets" class="button">Все билеты</a>
    <c:if test="${sessionScope.user.admin}">
      <a href="${pageContext.request.contextPath}/users" class="button">Пользователи</a>
    </c:if>
  </div>

  <c:if test="${not empty wagon}">
    <h2>Вагон №${wagon.number} (${wagon.typeDisplay})</h2>
    <a href="${pageContext.request.contextPath}/add-ticket?wagon_id=${wagon.id}" class="button button-success">Добавить билет</a>
  </c:if>

  <form action="delete-ticket" method="post" data-confirm="Удалить выбранные билеты?">
    <input type="hidden" name="wagon_id" value="${wagon.id}">
    <u:entity-table>
      <tr>
        <c:if test="${sessionScope.user.cashier}"><th>&nbsp;</th></c:if>
        <th>ID</th>
        <th>Вагон №</th>
        <th>Место</th>
        <th>Тип билета</th>
        <th>Пассажир</th>
        <th>Стоимость</th>
        <th>Дата покупки</th>
        <th>Продавец</th>
        <th>Действия</th>
      </tr>
      <c:forEach var="ticket" items="${tickets}">
        <c:choose><c:when test="${sessionScope.user.cashier}"><tr data-edit-url="${pageContext.request.contextPath}/edit-ticket?id=${ticket.id}"></c:when><c:otherwise><tr></c:otherwise></c:choose>
          <c:if test="${sessionScope.user.cashier}">
            <td><input type="checkbox" name="id" value="${ticket.id}"></td>
          </c:if>
          <td>${ticket.id}</td>
          <td>${ticket.wagonNumber}</td>
          <td>${ticket.seatNumber}</td>
          <td class="${ticket.child ? 'child' : (ticket.includesLuggage ? 'luggage' : '')}">${ticket.typeDisplay}</td>
          <td>${ticket.passengerName}</td>
          <td><fmt:formatNumber value="${ticket.finalPrice}" type="number" minFractionDigits="2" maxFractionDigits="2"/> бел. руб.</td>
          <td>${ticket.purchasedAt}</td>
          <td>${ticket.purchasedByName}</td>
          <td>
            <c:if test="${sessionScope.user.cashier}">
              <a href="${pageContext.request.contextPath}/edit-ticket?id=${ticket.id}" class="button button-warning">Изменить</a>
            </c:if>
          </td>
        </tr>
      </c:forEach>
    </u:entity-table>
    <c:if test="${sessionScope.user.cashier}">
      <button type="submit" class="button button-danger" data-confirm="Удалить выбранные билеты?">Удалить выбранные</button>
    </c:if>
  </form>
</div>
<script src="${pageContext.request.contextPath}/js/main.js?v=3" defer></script>
</body>
</html>
