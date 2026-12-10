<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
  <title>Авторизация</title>
  <style>
    body { font-family: Arial, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); margin: 0; padding: 0; display: flex; justify-content: center; align-items: center; min-height: 100vh; }
    .login-container { background: white; padding: 40px; border-radius: 10px; box-shadow: 0 10px 40px rgba(0,0,0,0.2); width: 350px; }
    h1 { text-align: center; color: #333; margin-bottom: 30px; }
    input { width: 100%; padding: 12px; margin: 10px 0; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
    button { width: 100%; padding: 12px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }
    button:hover { opacity: 0.9; }
    .error { color: red; text-align: center; margin-top: 10px; }
    .info { text-align: center; margin-top: 20px; font-size: 12px; color: #666; }
  </style>
</head>
<body>
<div class="login-container">
  <h1>Вход в систему</h1>
  <form action="login" method="post" data-validate>
    <input type="text" name="login" placeholder="Логин" required>
    <input type="password" name="password" placeholder="Пароль" required>
    <button type="submit">Войти</button>
  </form>
  <c:if test="${not empty error}">
    <div class="error">${error}</div>
  </c:if>
  <div class="info">
    <p>Тестовые учетные записи:</p>
    <p>admin / 123 - Администратор</p>
    <p>cashier / 123 - Кассир</p>
    <p>user / 123 - Пользователь</p>
  </div>
</div>
<script src="${pageContext.request.contextPath}/js/main.js?v=3" defer></script>
</body>
</html>