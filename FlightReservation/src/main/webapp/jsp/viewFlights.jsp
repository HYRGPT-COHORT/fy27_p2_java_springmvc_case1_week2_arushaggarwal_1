<%@page contentType="text/html;charset=UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:if test="${empty sessionScope.userId}">
	<c:redirect url="/login" />
</c:if>

<c:set var="role" value="${sessionScope.role}" />

<c:url var="adminDashboardUrl" value="/adminDashboard" />
<c:url var="addFlightUrl" value="/addFlight" />
<c:url var="myBookingsUrl" value="/myBookings" />
<c:url var="logoutUrl" value="/logout" />

<!DOCTYPE html>
<html>
<head>
<title>Flights</title>
</head>
<body>

	<h2>Available Flights</h2>

	<c:if test="${role eq 'ADMIN'}">
		<a href="${adminDashboardUrl}">Back to Admin Dashboard</a>
		<br>
		<br>

		<a href="${addFlightUrl}">Add Flight</a>
		<br>
		<br>
	</c:if>
	<form action="searchFlights" method="get">
		Flight No: <input type="text" name="flightNumber"> Source: <input
			type="text" name="source"> Destination: <input type="text"
			name="destination"> <input type="submit" value="Search">
		<a href="viewFlights">Show All Flights</a>
	</form>
	<br>
	<c:if test="${not empty msg}">
		<h3 style="color: red">${msg}</h3>
	</c:if>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>Flight No</th>
			<th>Source</th>
			<th>Destination</th>
			<th>Departure</th>
			<th>Arrival</th>
			<th>Journey Date</th>
			<th>Capacity</th>
			<th>Price</th>

			<c:if test="${role eq 'USER'}">
				<th>Book</th>
			</c:if>
		</tr>
		<c:if test="${empty flightList}">
			<h3>No Flights Available</h3>
		</c:if>
		<c:forEach items="${flightList}" var="f">
			<c:url var="bookFlightUrl" value="/bookFlight">
				<c:param name="id" value="${f.flightId}" />
			</c:url>

			<tr>
				<td>${f.flightId}</td>
				<td>${f.flightNumber}</td>
				<td>${f.source}</td>
				<td>${f.destination}</td>
				<td>${f.departureTime}</td>
				<td>${f.arrivalTime}</td>
				<td>${f.journeyDate}</td>
				<td>${f.capacity}</td>
				<td>${f.pricePerSeat}</td>

				<c:if test="${role eq 'USER'}">
					<td><a href="${bookFlightUrl}">Book</a></td>
				</c:if>
			</tr>
		</c:forEach>
	</table>

	<br>

	<c:if test="${role eq 'USER'}">
		<a href="${myBookingsUrl}">My Bookings</a>
		<br>
		<br>
	</c:if>

	<a href="${logoutUrl}">Logout</a>

</body>
</html>
