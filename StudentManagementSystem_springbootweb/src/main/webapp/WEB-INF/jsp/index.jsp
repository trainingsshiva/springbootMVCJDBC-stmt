<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
   pageEncoding="ISO-8859-1" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
WELCOME TO STUDENT MANAGEMENT SYSTEM<br>
${msg}
<form method="post" action="/login">
enter username : <input type="text" name="uname"/><br>
enter password : <input type="password" name="pwd"/><br>
<input type="submit" value="login"><input type="reset">
</form>
</body>
</html>