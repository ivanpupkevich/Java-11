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
  <title>${empty ticket ? "Покупка билета" : "Редактирование билета"}</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }
    .container { max-width: 500px; margin: 0 auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
    h1 { color: #333; margin-bottom: 30px; }
    label { display: block; margin-top: 15px; margin-bottom: 5px; font-weight: bold; }
    input, select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
    button { background: #27ae60; color: white; padding: 12px 30px; border: none; border-radius: 5px; cursor: pointer; margin-top: 20px; font-size: 16px; }
    button:hover { opacity: 0.9; }
    .back-btn { background: #667eea; text-decoration: none; padding: 12px 30px; color: white; border-radius: 5px; display: inline-block; margin-top: 20px; margin-left: 10px; }
    .checkbox { width: auto; margin-top: 10px; }
    .checkbox-label { display: inline; margin-left: 10px; }
    .error { color: red; margin-top: 10px; }
    .info { background: #e7f3fe; padding: 10px; border-radius: 5px; margin-bottom: 20px; }
  </style>
</head>
<body>
<u:entity-form>
  <h1>${empty ticket ? "Покупка билета" : "Редактирование билета"}</h1>

  <div class="info">
    <strong>Вагон №${wagon.number} (${wagon.typeDisplay})</strong><br>
    Базовая цена: <fmt:formatNumber value="${wagon.priceWithSmoking}" type="number" minFractionDigits="2" maxFractionDigits="2"/> бел. руб.<br>
    Детский билет: -50%<br>
    Багаж (для взрослого): +20%
  </div>

  <c:if test="${not empty error}">
    <div class="error">${error}</div>
  </c:if>

  <form action="${empty ticket ? 'add-ticket' : 'edit-ticket'}" method="post" data-validate>
    <input type="hidden" name="wagon_id" value="${wagon.id}">
    <c:if test="${not empty ticket}">
      <input type="hidden" name="id" value="${ticket.id}">
    </c:if>

    <label>Номер места:</label>
    <input type="number" name="seat_number" value="${ticket.seatNumber}" required min="1" max="${wagon.seats}">

    <label>ФИО пассажира:</label>
    <input type="text" name="passenger_name" value="${ticket.passengerName}" required>

    <div>
      <input type="checkbox" name="is_child" class="checkbox" ${ticket.child ? 'checked' : ''}>
      <label class="checkbox-label">Детский билет</label>
    </div>

    <div>
      <input type="checkbox" name="includes_luggage" class="checkbox" ${ticket.includesLuggage ? 'checked' : ''}>
      <label class="checkbox-label">Включить багаж (только для взрослого)</label>
    </div>

    <div>
      <button type="submit">${empty ticket ? "Купить" : "Сохранить"}</button>
      <a href="${pageContext.request.contextPath}/tickets?wagon_id=${wagon.id}" class="back-btn">Назад</a>
    </div>
  </form>
</u:entity-form>
<script src="${pageContext.request.contextPath}/js/main.js?v=3" defer></script>
</body>
</html>