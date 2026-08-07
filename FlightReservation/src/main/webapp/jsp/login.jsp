<%@page contentType="text/html;charset=UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
</head>
<body>
	<h2>Login</h2>
	<form action="checkLogin" method="post">
		Email <br> <input type="email" name="email" required> <br>
		<br> Password <br> <input type="password" name="password"
			required> <br>
		<br> <input type="submit" value="Login">
	</form>
	<br>
	<c:if test="${not empty msg}">
${msg}
</c:if>
	<br>
	<br>
	<a href="signup"> Create Account </a>
</body>
</html>