package com.flight.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.flight.model.Booking;

@Repository
public class BookingDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	public void saveBooking(Booking booking) {
		String sql = "insert into booking(booking_date,journey_date,seats,total_price,status,flight_id,user_id) values(?,?,?,?,?,?,?)";
		jdbcTemplate.update(sql, booking.getBookingDate(), booking.getJourneyDate(), booking.getSeats(),
				booking.getTotalPrice(), booking.getStatus(), booking.getFlightId(), booking.getUserId());
	}

	public List<Booking> getBookingsByUser(long userId) {
		String sql = "select * from booking where user_id=?";
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Booking.class), userId);
	}

	public Booking getLastBooking() {
		String sql = "select * from booking order by booking_id desc limit 1";
		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Booking.class));
	}

	public Booking getBookingById(long bookingId) {
		String sql = "select * from booking where booking_id=?";
		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Booking.class), bookingId);
	}
	public void cancelBooking(long bookingId) {
		   String sql =
		   "update booking set status='CANCELLED' where booking_id=?";
		   jdbcTemplate.update(sql, bookingId);
		}
}