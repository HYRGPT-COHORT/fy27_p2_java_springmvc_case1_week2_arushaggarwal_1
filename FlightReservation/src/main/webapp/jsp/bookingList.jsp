<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Bookings</title>
</head>
<body>
	<h2>My Bookings</h2>
	<table border="1">
		<tr>
			<th>Booking ID</th>
			<th>Flight ID</th>
			<th>Journey Date</th>
			<th>Passengers</th>
			<th>Action</th>
		</tr>
		<c:forEach var="b" items="${list}">
			<tr>
				<td>${b.id}</td>
				<td>${b.flightId}</td>
				<td>${b.journeyDate}</td>
				<td>${b.passengers}</td>
				<td><a href= "canceBooking?id=${b.id}">Cancel</a></td>
			</tr>
		</c:forEach>
		
	</table>
	<br>
	<a href="home">Back to Home</a>
</body>
</html>