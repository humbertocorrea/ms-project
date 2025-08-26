package br.com.hrcsystems.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
    	System.out.println(">> tela login");
        return "login"; // O nome da view que você quer renderizar
    }
}
