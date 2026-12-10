<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib tagdir="/WEB-INF/tags" prefix="u"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
  <title>Управление пользователями</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }
    .container { max-width: 1000px; margin: 0 auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
    h1 { color: #333; border-bottom: 3px solid #667eea; padding-bottom: 10px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
    th { background: #667eea; color: white; }
    tr:nth-child(even) { background: #f9f9f9; }
    .button { background: #667eea; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; display: inline-block; margin: 5px; }
    .button-danger { background: #e74c3c; }
    .button-success { background: #27ae60; }
    .button-warning { background: #f39c12; }
    .user-info { float: right; font-size: 14px; color: #666; }
    .admin { color: #e74c3c; font-weight: bold; }
    .cashier { color: #f39c12; }
  </style>
</head>
<body>
<div class="container">
  <div class="user-info">
    Добро пожаловать, ${sessionScope.user.fullName} (${sessionScope.user.role})
    | <a href="${pageContext.request.contextPath}/logout">Выход</a>
  </div>
  <h1>Управление пользователями</h1>

  <div>
    <a href="${pageContext.request.contextPath}/wagons" class="button">Вагоны</a>
    <a href="${pageContext.request.contextPath}/tickets" class="button">Все билеты</a>
    <a href="${pageContext.request.contextPath}/add-user" class="button button-success">Добавить пользователя</a>
  </div>

  <form action="delete-user" method="post" data-confirm="Удалить выбранных пользователей?">
    <u:entity-table>
      <tr>
        <th>&nbsp;</th>
        <th>ID</th>
        <th>Логин</th>
        <th>ФИО</th>
        <th>Роль</th>
        <th>Дата регистрации</th>
        <th>Действия</th>
      </tr>
      <c:forEach var="user" items="${users}">
        <c:choose><c:when test="${sessionScope.user.admin}"><tr data-edit-url="${pageContext.request.contextPath}/edit-user?id=${user.id}"></c:when><c:otherwise><tr></c:otherwise></c:choose>
          <td><input type="checkbox" name="id" value="${user.id}" ${user.id == sessionScope.user.id ? 'disabled' : ''}></td>
          <td>${user.id}</td>
          <td>${user.login}</td>
          <td>${user.fullName}</td>
          <td class="${user.role == 'admin' ? 'admin' : (user.role == 'cashier' ? 'cashier' : '')}">${user.role}</td>
          <td>${user.createdAt}</td>
          <td>
            <a href="${pageContext.request.contextPath}/edit-user?id=${user.id}" class="button button-warning">Изменить</a>
          </td>
        </tr>
      </c:forEach>
    </u:entity-table>
    <button type="submit" class="button button-danger" data-confirm="Удалить выбранных пользователей?">Удалить выбранные</button>
  </form>
</div>
<script src="${pageContext.request.contextPath}/js/main.js?v=3" defer></script>
</body>
</html>