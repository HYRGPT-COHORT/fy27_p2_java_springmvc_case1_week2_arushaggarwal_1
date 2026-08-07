package com.flight.dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.flight.model.User;

@Repository
public class UserDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	public boolean register(User user) {
		String sql = "insert into user(name,email,password,role) values(?,?,?,?)";
		try {
		jdbcTemplate.update(sql, user.getName(), user.getEmail(), user.getPassword(), user.getRole());
		return true;
		}
		catch(Exception e) {
			return false;
		}
	}

	public User login(String email, String password) {
		String sql = "select * from user where email=? and password=?";
		List<User> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), email, password);
		if (list.isEmpty())
			return null;
		return list.get(0);
	}

	public List<User> getAllUsers() {
		return jdbcTemplate.query("select * from user", new BeanPropertyRowMapper<>(User.class));
	}
}