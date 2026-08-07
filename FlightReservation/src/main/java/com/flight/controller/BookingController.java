package com.flight.controller;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flight.dao.BookingDao;
import com.flight.dao.FlightDao;
import com.flight.dao.TicketDao;
import com.flight.model.Booking;
import com.flight.model.Flight;
import com.flight.model.Ticket;

@Controller
public class BookingController {
	@Autowired
	private BookingDao bookingDao;
	@Autowired
	private FlightDao flightDao;
	@Autowired
	private TicketDao ticketDao;

	@GetMapping("/bookFlight")
	public String bookFlight(@RequestParam("id") long id, Model model) {
		Flight flight = flightDao.getFlightById(id);
		model.addAttribute("flight", flight);
		return "bookFlight";
	}

	@PostMapping("/confirmBooking")
	public String confirmBooking(@RequestParam("flightId") long flightId,
			@RequestParam("passengerName") String passengerName, @RequestParam("gender") String gender,
			@RequestParam("age") int age,@RequestParam("seats") int seats, HttpSession session, Model model) {
		long userId = (Long) session.getAttribute("userId");
		Flight flight = flightDao.getFlightById(flightId);
		Booking booking = new Booking();
		booking.setBookingDate(Date.valueOf(LocalDate.now()));
		booking.setJourneyDate(flight.getJourneyDate());

		booking.setSeats(seats);
		booking.setTotalPrice(seats * flight.getPricePerSeat());
		booking.setStatus("CONFIRMED");
		booking.setFlightId(flightId);
		booking.setUserId(userId);
		bookingDao.saveBooking(booking);
		Booking lastBooking = bookingDao.getLastBooking();
		Ticket ticket = new Ticket();
		ticket.setPassengerName(passengerName);
		ticket.setGender(gender);
		ticket.setAge(age);
		ticket.setJourneyDate(flight.getJourneyDate());
		ticket.setSeatNo("A" + lastBooking.getBookingId());
		ticket.setBookingId(lastBooking.getBookingId());
		ticket.setStatus("CONFIRMED");
		ticketDao.saveTicket(ticket);
		Ticket savedTicket = ticketDao.getTicket(lastBooking.getBookingId());

		model.addAttribute("booking", lastBooking);

		model.addAttribute("ticket", savedTicket);
		model.addAttribute("flight", flight);
		return "bookingConfirmation";
	}

	@GetMapping("/myBookings")
	public String myBookings(HttpSession session, Model model) {
		long userId = (Long) session.getAttribute("userId");
		List<Booking> bookingList = bookingDao.getBookingsByUser(userId);
		model.addAttribute("bookingList", bookingList);
		return "myBookings";
	}

	@GetMapping("/viewTicket")
	public String viewTicket(@RequestParam("bookingId") long bookingId, Model model) {
		Booking booking = bookingDao.getBookingById(bookingId);
		Ticket ticket = ticketDao.getTicket(bookingId);
		Flight flight = flightDao.getFlightById(booking.getFlightId());
		model.addAttribute("booking", booking);
		model.addAttribute("ticket", ticket);
		model.addAttribute("flight", flight);
		return "ticket";
	}

	@GetMapping("/cancelBooking")
	public String cancelBooking(@RequestParam("bookingId") long bookingId, HttpSession session) {
		Booking booking = bookingDao.getBookingById(bookingId);
		booking.setStatus("CANCELLED");
		ticketDao.cancelTicket(bookingId);
		bookingDao.cancelBooking(bookingId);
		return "redirect:/myBookings";
	}
}