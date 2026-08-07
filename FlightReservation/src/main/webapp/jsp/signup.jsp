<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Sign Up</title>
</head>
<body>
	<h2>Create Account</h2>

	<form action="register" method="post">
		Name <br> <input type="text" name="name" required> <br>
		<br> Email <br> <input type="email" name="email" required>
		<br>
		<br> Password <br> <input type="password" name="password"
			required> <br>
		<br> <input type="submit" value="Register">
	</form>

	<c:if test="${not empty msg}">
		<h3 style="color: red">${msg}</h3>
	</c:if>

	<br>
	<a href="login">Already have account? Login</a>
</body>
</html>
