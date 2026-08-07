package com.flight.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.flight.model.Flight;

@Repository
public class FlightDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<Flight> getAllFlights() {
		return jdbcTemplate.query("select * from flight", new BeanPropertyRowMapper<>(Flight.class));
	}

	public Flight getFlightById(long id) {
		String sql = "select * from flight where flight_id=?";
		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Flight.class), id);
	}

	public void addFlight(Flight flight) {
		   String sql = "INSERT INTO flight (flight_number, source, destination, departure_time,arrival_time, journey_date, capacity, price_per_seat ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		   jdbcTemplate.update(sql,flight.getFlightNumber(),flight.getSource(),flight.getDestination(),
		           flight.getDepartureTime(), flight.getArrivalTime(),flight.getJourneyDate(), flight.getCapacity(),flight.getPricePerSeat());
		}

	public void deleteFlight(long id) {
		jdbcTemplate.update("delete from flight where flight_id=?", id);
	}

	public List<Flight> searchFlights(String flightNumber, String source, String destination) {
		if (flightNumber == null)
			flightNumber = "";
		if (source == null)
			source = "";
		if (destination == null)
			destination = "";
		String sql = "SELECT * FROM flight WHERE flight_number LIKE ? AND source LIKE ? AND destination LIKE ?";
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Flight.class), "%" + flightNumber + "%", "%" + source + "%", "%" + destination + "%");
	}
}