<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib tagdir="/WEB-INF/tags" prefix="u"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
  <title>${empty user ? "Добавление пользователя" : "Редактирование пользователя"}</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }
    .container { max-width: 500px; margin: 0 auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
    h1 { color: #333; margin-bottom: 30px; }
    label { display: block; margin-top: 15px; margin-bottom: 5px; font-weight: bold; }
    input, select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
    button { background: #27ae60; color: white; padding: 12px 30px; border: none; border-radius: 5px; cursor: pointer; margin-top: 20px; font-size: 16px; }
    button:hover { opacity: 0.9; }
    .back-btn { background: #667eea; text-decoration: none; padding: 12px 30px; color: white; border-radius: 5px; display: inline-block; margin-top: 20px; margin-left: 10px; }
  </style>
</head>
<body>
<u:entity-form>
  <h1>${empty user ? "Добавление пользователя" : "Редактирование пользователя"}</h1>

  <form action="${empty user ? 'add-user' : 'edit-user'}" method="post" data-validate>
    <c:if test="${not empty user}">
      <input type="hidden" name="id" value="${user.id}">
    </c:if>

    <label>Логин:</label>
    <input type="text" name="login" value="${user.login}" required>

    <c:if test="${empty user}">
      <label>Пароль:</label>
      <input type="password" name="password" required>
    </c:if>

    <label>ФИО:</label>
    <input type="text" name="full_name" value="${user.fullName}" required>

    <label>Роль:</label>
    <select name="role" required>
      <option value="user" ${user.role == 'user' ? 'selected' : ''}>Пользователь</option>
      <option value="cashier" ${user.role == 'cashier' ? 'selected' : ''}>Кассир</option>
      <option value="admin" ${user.role == 'admin' ? 'selected' : ''}>Администратор</option>
    </select>

    <div>
      <button type="submit">Сохранить</button>
      <a href="${pageContext.request.contextPath}/users" class="back-btn">Назад</a>
    </div>
  </form>
</u:entity-form>
<script src="${pageContext.request.contextPath}/js/main.js?v=3" defer></script>
</body>
</html>