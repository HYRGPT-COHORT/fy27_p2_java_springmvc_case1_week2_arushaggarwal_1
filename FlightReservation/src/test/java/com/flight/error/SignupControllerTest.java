package com.flight.error;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class SignupControllerTest {
	@Test
	public void signupPageTest() {
		String page = "signup";
		assertEquals("signup", page);
	}
}