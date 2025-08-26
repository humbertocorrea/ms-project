package br.com.hrcsystems.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.hrcsystems.model.UserModel;
import br.com.hrcsystems.service.UserService;

@RestController
@RequestMapping("/login")
public class UserController {

    @Autowired
    private UserService userService;

    // Endpoint para login
    @PostMapping("/authenticate")
    public ResponseEntity<String> login(@RequestBody UserModel user) {
        // Chama o serviço de autenticação para verificar as credenciais
        boolean isAuthenticated = userService.authenticate(user.getUsername(), user.getPassword());

        if (isAuthenticated) {
            // Se a autenticação for bem-sucedida, retorna um status 200 OK
        	System.out.println("Login bem-sucedido");
            return ResponseEntity.ok("Login bem-sucedido");
        } else {
            // Se a autenticação falhar, retorna um status 401 Unauthorized
            return ResponseEntity.status(401).body("Usuário ou senha inválidos");
        }
    }

    // Endpoint para a recuperação de senha
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody UserModel user) {
        // Chama o serviço de redefinição de senha
        boolean isEmailSent = userService.sendPasswordResetLink(user.getUsername());

        if (isEmailSent) {
            // Se o link for enviado com sucesso, retorna um status 200 OK
            return ResponseEntity.ok("Um link de redefinição de senha foi enviado para seu email.");
        } else {
            // Se houver erro no envio do link, retorna um erro
            return ResponseEntity.status(400).body("Erro ao solicitar redefinição de senha.");
        }
    }
}
