<%@page contentType="text/html;charset=UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
<title>My Bookings</title>
</head>
<body>
	<h2>My Bookings</h2>
	<table border="1">
		<tr>
			<th>Booking ID</th>
			<th>Journey Date</th>
			<th>Seats</th>
			<th>Total Price</th>
			<th>Status</th>
			<th>Ticket</th>
			<th>Cancel</th>
		</tr>
		<c:forEach items="${bookingList}" var="b">
			<tr>
				<td>${b.bookingId}</td>
				<td>${b.journeyDate}</td>
				<td>${b.seats}</td>
				<td>${b.totalPrice}</td>
				<td>${b.status}</td>
				<td><a href="viewTicket?bookingId=${b.bookingId}"> View </a></td>
				<td><a href="cancelBooking?bookingId=${b.bookingId}">
						Cancel </a></td>
			</tr>
		</c:forEach>
	</table>
	<br>
	<a href="viewFlights"> Back </a>
</body>
</html>