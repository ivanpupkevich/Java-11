<%@page isErrorPage="true" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Ошибка</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 50px; text-align: center; }
    .error-box { background-color: #ffebee; border-left: 6px solid #f44336; padding: 20px; margin: 20px auto; max-width: 500px; }
    .back-btn { background-color: #4CAF50; color: white; padding: 10px 20px; text-decoration: none; display: inline-block; }
  </style>
</head>
<body>
<div class="error-box">
  <h2>Ошибка работы приложения</h2>
  <p>Пожалуйста, обратитесь к системному администратору.</p>
  <a href="${pageContext.request.contextPath}/wagons" class="back-btn">Вернуться на главную</a>
</div>
</body>
</html>