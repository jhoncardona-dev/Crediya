package co.com.crediya.model.user.gateways;

import co.com.crediya.model.user.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);

    List<User> findAll();

    Optional<User> findByDocumentoIdentidad(String documentoIdentidad);

    void delete(User user);
}
