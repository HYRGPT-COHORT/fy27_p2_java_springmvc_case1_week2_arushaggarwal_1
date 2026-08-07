<%@page contentType="text/html;charset=UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:if test="${sessionScope.role ne 'ADMIN'}">
	<c:redirect url="/login" />
</c:if>

<c:url var="addFlightUrl" value="/addFlight" />
<c:url var="viewFlightsUrl" value="/viewFlights" />
<c:url var="logoutUrl" value="/logout" />

<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard</title>
</head>
<body>

	<h1>Admin Dashboard</h1>
	<hr>

	<a href="${addFlightUrl}">Add Flight</a>
	<br>
	<br>

	<a href="${viewFlightsUrl}">View Flights</a>
	<br>
	<br>

	<a href="${logoutUrl}">Logout</a>

</body>
</html>
