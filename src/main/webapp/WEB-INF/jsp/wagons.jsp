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
  <title>Список вагонов</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }
    .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
    h1 { color: #333; border-bottom: 3px solid #667eea; padding-bottom: 10px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
    th { background: #667eea; color: white; }
    tr:nth-child(even) { background: #f9f9f9; }
    tr:hover { background: #f0f0f0; }
    .button { background: #667eea; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; display: inline-block; margin: 5px; }
    .button-danger { background: #e74c3c; }
    .button-success { background: #27ae60; }
    .button-warning { background: #f39c12; }
    .actions { margin-top: 20px; }
    .user-info { float: right; font-size: 14px; color: #666; }
    .free-seats { color: #27ae60; font-weight: bold; }
    .sold-seats { color: #e74c3c; }
    .nav { margin-bottom: 20px; }
  </style>
</head>
<body>
<div class="container">
  <div class="user-info">
    Добро пожаловать, ${sessionScope.user.fullName} (${sessionScope.user.role})
    | <a href="${pageContext.request.contextPath}/logout">Выход</a>
  </div>
  <h1>Список вагонов</h1>

  <div class="nav">
    <a href="${pageContext.request.contextPath}/" class="button">Главная</a>
    <c:if test="${sessionScope.user.admin}">
      <a href="${pageContext.request.contextPath}/users" class="button">Пользователи</a>
    </c:if>
    <a href="${pageContext.request.contextPath}/tickets" class="button">Все билеты</a>
    <c:if test="${sessionScope.user.admin}">
      <a href="${pageContext.request.contextPath}/add-wagon" class="button button-success">Добавить вагон</a>
    </c:if>
  </div>

  <form action="delete-wagon" method="post" data-confirm="Удалить выбранные вагоны?">
    <u:entity-table>
      <tr>
        <c:if test="${sessionScope.user.admin}"><th>&nbsp;</th></c:if>
        <th>№</th>
        <th>Тип</th>
        <th>Мест всего</th>
        <th>Свободно</th>
        <th>Продано</th>
        <th>Проводник</th>
        <th>Для некурящих</th>
        <th>Цена билета</th>
        <th>Выручка</th>
        <th>Действия</th>
      </tr>
      <c:forEach var="wagon" items="${wagons}">
        <c:choose><c:when test="${sessionScope.user.admin}"><tr data-edit-url="${pageContext.request.contextPath}/edit-wagon?id=${wagon.id}"></c:when><c:otherwise><tr></c:otherwise></c:choose>
          <c:if test="${sessionScope.user.admin}">
            <td><input type="checkbox" name="id" value="${wagon.id}"></td>
          </c:if>
          <td>${wagon.number}</td>
          <td>${wagon.typeDisplay}</td>
          <td>${wagon.seats}</td>
          <td class="free-seats">${wagon.freeSeats}</td>
          <td class="sold-seats">${wagon.soldSeats}</td>
          <td>${wagon.conductorName}</td>
          <td>${wagon.nonSmoking ? "Да" : "Нет"}</td>
          <td><fmt:formatNumber value="${wagon.priceWithSmoking}" type="number" minFractionDigits="2" maxFractionDigits="2"/> бел. руб.</td>
          <td><fmt:formatNumber value="${wagon.totalRevenue}" type="number" minFractionDigits="2" maxFractionDigits="2"/> бел. руб.</td>
          <td>
            <a href="${pageContext.request.contextPath}/tickets?wagon_id=${wagon.id}" class="button">Билеты</a>
            <a href="${pageContext.request.contextPath}/edit-wagon?id=${wagon.id}" class="button button-warning">Изменить</a>
          </td>
        </tr>
      </c:forEach>
    </u:entity-table>
    <c:if test="${sessionScope.user.admin}">
      <div class="actions">
        <button type="submit" class="button button-danger" data-confirm="Удалить выбранные вагоны?">Удалить выбранные</button>
      </div>
    </c:if>
  </form>
</div>
<script src="${pageContext.request.contextPath}/js/main.js?v=3" defer></script>
</body>
</html>