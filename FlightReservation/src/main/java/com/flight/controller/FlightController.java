package com.flight.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flight.dao.FlightDao;
import com.flight.model.Flight;

@Controller
public class FlightController {
	@Autowired
	private FlightDao flightDao;

	@GetMapping("/addFlight")
	public String addFlightPage(Model model) {
		model.addAttribute("flight", new Flight());
		return "addFlight";
	}

	@PostMapping("/saveFlight")
	public String saveFlight(@ModelAttribute Flight flight, HttpSession session) {
		String role = (String) session.getAttribute("role");
		if (role == null || !role.equalsIgnoreCase("ADMIN")) {
			return "redirect:/login";
		}
		flightDao.addFlight(flight);
		return "redirect:/viewFlights";
	}

	@GetMapping("/viewFlights")
	public String viewFlights(Model model) {
		List<Flight> list = flightDao.getAllFlights();
		model.addAttribute("flightList", list);
		return "viewFlights";
	}

	@GetMapping("/flightDetails")
	public String flightDetails(@RequestParam("id") long id, Model model) {
		Flight flight = flightDao.getFlightById(id);
		model.addAttribute("flight", flight);
		return "flightDetails";
	}

	@GetMapping("/deleteFlight")
	public String deleteFlight(@RequestParam("id") long id, HttpSession session) {
		String role = (String) session.getAttribute("role");
		if (role == null || !role.equalsIgnoreCase("ADMIN")) {
			return "redirect:/login";
		}
		flightDao.deleteFlight(id);
		return "redirect:/viewFlights";
	}
	
	@GetMapping("/searchFlights")
	public String searchFlights(
	       @RequestParam(required = false) String flightNumber,
	       @RequestParam(required = false) String source,
	       @RequestParam(required = false) String destination,
	       Model model) {
	   List<Flight> flightList = flightDao.searchFlights(flightNumber, source, destination);
	   model.addAttribute("flightList", flightList);
	   if (flightList.isEmpty()) {
	       model.addAttribute("msg", "No Flights Available");
	   }
	   return "viewFlights";
	}
}