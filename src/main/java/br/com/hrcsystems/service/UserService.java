package br.com.hrcsystems.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.hrcsystems.model.UserModel;
import br.com.hrcsystems.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 🔍 Buscar usuário pelo username
    public Optional<UserModel> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // 🔑 Autenticar usuário
    public boolean authenticate(String username, String password) {
        return userRepository.findByUsername(username)
                .map(user -> user.getPassword().equals(password))
                .orElse(false);
    }

    // 📌 Verificar se o usuário está ativo
    public boolean isUserActive(String username) {
        return userRepository.findByUsername(username)
                .map(UserModel::getIsActive)
                .orElse(false);
    }

    // 🔄 Atualizar status do usuário (Ativar/Desativar)
    public boolean updateUserStatus(String username, boolean isActive) {
        Optional<UserModel> userOpt = userRepository.findByUsername(username);
		if (username == null || username.isEmpty()) {
			return false; // Retorna falso se o username for nulo ou vazio
        }
        if (userOpt.isPresent()) {
            UserModel user = userOpt.get();
            user.setIsActive(isActive);
            userRepository.save(user); // Salva a atualização no banco
            return true;
        }
        
        return false;
    }

    
    
    // ✉️ Enviar link de redefinição de senha
    public boolean sendPasswordResetLink(String email) {
        Optional<UserModel> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            // Aqui entraria a lógica de envio de e-mail
            System.out.println("🔗 Link de redefinição enviado para: " + email);
            return true;
        }
        return false;
    }
}
