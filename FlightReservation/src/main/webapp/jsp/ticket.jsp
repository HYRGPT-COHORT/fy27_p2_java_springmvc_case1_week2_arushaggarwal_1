<%@page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Ticket</title>
</head>
<body>
	<h1>E-Ticket</h1>
	<hr>
	PNR : ${ticket.pnrNo}
	<br>
	<br> Passenger : ${ticket.passengerName}
	<br>
	<br> Gender : ${ticket.gender}
	<br>
	<br> Age : ${ticket.age}
	<br>
	<br> Flight : ${flight.flightNumber}
	<br>
	<br> Source : ${flight.source}
	<br>
	<br> Destination : ${flight.destination}
	<br>
	<br> Journey Date : ${booking.journeyDate}
	<br>
	<br> Seat : ${ticket.seatNo}
	<br>
	<br> Status : ${ticket.status}
	<br>
	<br>
	<a href="myBookings"> Back </a>
</body>
</html>