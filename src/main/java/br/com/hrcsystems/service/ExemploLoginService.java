package br.com.hrcsystems.service;

import javax.security.auth.Subject;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.LoginException;

public class ExemploLoginService {
    public static void main(String[] args) throws LoginException {
        String username = "usuario";
        String password = "senha";

        CallbackHandler callbackHandler = new SimpleCallbackHandler(username, password);
        LoginContext loginContext = new LoginContext("ExemploLoginService", callbackHandler);

        loginContext.login();

        Subject subject = loginContext.getSubject();
        System.out.println("Usuário autenticado: " + subject.getPrincipals());
    }
}
