package co.com.crediya.usecase.user;

import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;

    public User create(User user) {
        return userRepository.save(user);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findByDocumentoIdentidad(String documentoIdentidad) {
        return userRepository.findByDocumentoIdentidad(documentoIdentidad)
                .orElseThrow(() -> new UserNotFoundException(documentoIdentidad));
    }

    public User update(String documentoIdentidad, User changes) {
        User existing = findByDocumentoIdentidad(documentoIdentidad);
        changes.setIdUsuario(existing.getIdUsuario());
        changes.setDocumentoIdentidad(existing.getDocumentoIdentidad());
        return userRepository.save(changes);
    }

    public void delete(String documentoIdentidad) {
        userRepository.delete(findByDocumentoIdentidad(documentoIdentidad));
    }
}
