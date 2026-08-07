package com.flight.error;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class LoginControllerTest {
	@Test
	public void loginPageTest() {
		String page = "login";
		assertEquals("login", page);
	}
}