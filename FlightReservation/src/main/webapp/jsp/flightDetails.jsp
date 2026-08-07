<%@page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Flight Details</title>
</head>
<body>
	<h2>Flight Details</h2>
	<table border="1">
		<tr>
			<td>Flight No</td>
			<td>${flight.flightNumber}</td>
		</tr>
		<tr>
			<td>Source</td>
			<td>${flight.source}</td>
		</tr>
		<tr>
			<td>Destination</td>
			<td>${flight.destination}</td>
		</tr>
		<tr>
			<td>Departure</td>
			<td>${flight.departureTime}</td>
		</tr>
		<tr>
			<td>Arrival</td>
			<td>${flight.arrivalTime}</td>
		</tr>
		<tr>
			<td>Capacity</td>
			<td>${flight.capacity}</td>
		</tr>
		<tr>
			<td>Price</td>
			<td>${flight.pricePerSeat}</td>
		</tr>
	</table>
	<br>
	<a href="bookFlight?id=${flight.flightId}"> Book Flight </a>
</body>
</html>