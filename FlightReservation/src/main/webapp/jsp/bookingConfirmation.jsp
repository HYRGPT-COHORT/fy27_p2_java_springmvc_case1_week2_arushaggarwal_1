<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Booking Confirmed</title>
</head>
<body>
	<h1>Booking Successful</h1>
	<hr>
	<h3>PNR : PNR ${booking.bookingId}</h3>
	<h3>Passenger : ${ticket.passengerName}</h3>
	<h3>Gender : ${ticket.gender}</h3>
	<h3>Age : ${ticket.age}</h3>
	<h3>Flight : ${flight.flightNumber}</h3>
	<h3>Route : ${flight.source} - ${flight.destination}</h3>
	<h3>Journey : ${booking.journeyDate}</h3>
	<h3>Seat : ${ticket.seatNo}</h3>
	<h3>Total Price : ₹ ${booking.totalPrice}</h3>
	<h3>Status : ${booking.status}</h3>
	<br>
	<a href="viewFlights"> Book Another Flight </a>
	<br>
	<br>
	<a href="myBookings"> My Bookings </a>
</body>
</html>