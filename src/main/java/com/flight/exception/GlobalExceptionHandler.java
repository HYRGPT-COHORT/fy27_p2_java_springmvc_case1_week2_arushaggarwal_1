package com.flight.exception;
 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
 
/**
*
* Catches any exception thrown from a controller method and shows a
* friendly error page instead of a raw Tomcat stack trace page.
*/
@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public String handleException(Exception ex, Model model) {
		model.addAttribute("errorMessage", ex.getMessage());
		return "error";
	}
}