<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Book Flight</title>
</head>
<body>
	<h2>Book Flight</h2>
	<form action="confirmBooking" method="post">
		<input type="hidden" name="flightId" value="${flight.flightId}">
		<table border="1">
			<tr>
				<td>Flight Number</td>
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
				<td>Price</td>
				<td>${flight.pricePerSeat}</td>
			</tr>
			<tr>
				<td>Passenger Name</td>
				<td><input type="text" name="passengerName" required></td>
			</tr>
			<tr>
				<td>Gender</td>
				<td><select name="gender">
						<option>Male</option>
						<option>Female</option>
						<option>Other</option>
				</select></td>
			</tr>
			<tr>
				<td>Age</td>
				<td><input type="number" name="age" required></td>
			</tr>
			<tr>
				<td>No Of Seats</td>
				<td><input type="number" name="seats" value="1" required>
				</td>
			</tr>
			<tr>
				<td colspan="2"><input type="submit" value="Confirm Booking">
				</td>
			</tr>
		</table>
	</form>
</body>
</html>