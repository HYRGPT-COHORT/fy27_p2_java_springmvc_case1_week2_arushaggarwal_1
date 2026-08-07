package com.flight.controller;

import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.flight.dao.UserDao;
import com.flight.model.User;

@Controller
public class UserController {

	@Autowired
	private UserDao userDao;

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/signup")
	public String signupPage(Model model) {
		model.addAttribute("user", new User());
		return "signup";
	}

	@PostMapping("/register")
	public String register(@ModelAttribute("user") User user, Model model) {

		user.setRole("USER");

		boolean success = userDao.register(user);

		if (success) {
			return "redirect:/login";
		}

		model.addAttribute("msg", "Email already exists.");
		return "signup";
	}

	@GetMapping("/login")
	public String loginPage(Model model) {
		model.addAttribute("user", new User());
		return "login";
	}

	@PostMapping("/checkLogin")
	public String checkLogin(@ModelAttribute("user") User user, HttpSession session, Model model) {

		User loggedInUser = userDao.login(user.getEmail(), user.getPassword());

		if (loggedInUser == null) {
			model.addAttribute("msg", "Invalid Email or Password");
			return "login";
		}

		String role = loggedInUser.getRole() == null ? "" : loggedInUser.getRole().trim().toUpperCase(Locale.ROOT);

		loggedInUser.setRole(role);

		session.setAttribute("userId", loggedInUser.getUserId());
		session.setAttribute("userName", loggedInUser.getName());
		session.setAttribute("role", role);
		session.setAttribute("user", loggedInUser);

		if ("ADMIN".equals(role)) {
			return "redirect:/adminDashboard";
		}

		return "userDashboard";
	}

	@GetMapping("/adminDashboard")
	public String adminDashboard(HttpSession session) {
		if (!isAdmin(session)) {
			return "redirect:/login";
		}

		return "adminDashboard";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}

	private boolean isAdmin(HttpSession session) {
		Object role = session.getAttribute("role");

		return role != null && "ADMIN".equalsIgnoreCase(role.toString());
	}
}
