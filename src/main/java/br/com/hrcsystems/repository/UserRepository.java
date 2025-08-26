package br.com.hrcsystems.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import br.com.hrcsystems.model.UserModel;
import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserModel, Long> {
    
    // 🔍 Buscar usuário pelo username
    Optional<UserModel> findByUsername(String username);

    // 🔍 Buscar usuário pelo email
    Optional<UserModel> findByEmail(String email);
}