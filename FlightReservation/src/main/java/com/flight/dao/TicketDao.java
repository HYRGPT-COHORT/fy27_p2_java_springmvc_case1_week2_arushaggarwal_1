package com.flight.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.flight.model.Ticket;

@Repository
public class TicketDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public void saveTicket(Ticket ticket) {
		String sql = "insert into ticket(passenger_name,gender,age,journey_date,seat_no,booking_id,status) values(?,?,?,?,?,?,?)";
		jdbcTemplate.update(sql, ticket.getPassengerName(), ticket.getGender(), ticket.getAge(),
				ticket.getJourneyDate(), ticket.getSeatNo(), ticket.getBookingId(), ticket.getStatus());
	}

	public List<Ticket> getTicketsByBooking(long bookingId) {
		String sql = "select * from ticket where booking_id=?";
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Ticket.class), bookingId);
	}

	public Ticket getTicket(long bookingId) {

		String sql = "select * from ticket where booking_id=?";
		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Ticket.class), bookingId);

	}
	public void cancelTicket(long bookingId) {
		   String sql ="update ticket set status='CANCELLED' where booking_id=?";
		   jdbcTemplate.update(sql, bookingId);
		}
	

}
