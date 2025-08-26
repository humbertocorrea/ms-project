package br.com.hrcsystems.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping("/home")
	public String home(HttpServletRequest request) {
	    request.setAttribute("pageTitle", "HRC - Home");
	    System.out.println(">> tela home");
	    return "home";
	}
}
