<%@page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Flight</title>
</head>
<body>
	<h2>Add Flight</h2>
	<form action="saveFlight" method="post">
		Flight Number <br> <input type="text" name="flightNumber"
			required> 
			<br> <br> Source <br> <input
			type="text" name="source" required> <br> <br>
		Destination <br> <input type="text" name="destination" required>
		<br> <br> Departure Time <br> <input type="text"
			name="departureTime" placeholder="09:30" required> <br>
			
		<tr>
			<td>Journey Date</td><td><input type="date" name="journeyDate" required></td>
		</tr>
		
		<br> Arrival Time <br> <input type="text" name="arrivalTime"
			placeholder="11:30" required> <br> <br> Capacity <br>
		<input type="number" name="capacity" required> <br> <br>
		Price Per Seat <br> <input type="number" name="pricePerSeat"
			required> <br> <br> <input type="submit"
			value="Add Flight">
	</form>
	<br>
	<a href="adminDashboard"> Back </a>
</body>
</html>