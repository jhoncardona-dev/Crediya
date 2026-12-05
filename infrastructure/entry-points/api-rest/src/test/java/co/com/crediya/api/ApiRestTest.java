package co.com.crediya.api;

import co.com.crediya.model.role.gateways.RoleRepository;
import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import co.com.crediya.usecase.user.UserNotFoundException;
import co.com.crediya.usecase.user.UserUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ApiRestTest {
    private InMemoryUserRepository repository;
    private ApiRest api;

    @BeforeEach
    void setUp() {
        repository = new InMemoryUserRepository();
        RoleRepository roles = List::of;
        api = new ApiRest(new UserUseCase(repository), roles);
    }

    @Test
    void createsUserWithTheCrediyaFields() {
        var response = api.create(user("123", "Ana"));

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("123", response.getBody().getDocumentoIdentidad());
        assertEquals("CLIENTE", response.getBody().getIdRol());
    }

    @Test
    void exposesListFindUpdateAndDeleteByIdentityDocument() {
        api.create(user("123", "Ana"));
        assertEquals(1, api.findAll().size());
        assertEquals("Ana", api.findByDocumentoIdentidad("123").getNombre());

        User updated = api.update("123", user("ignored", "Andrea"));
        assertEquals("123", updated.getDocumentoIdentidad());
        assertEquals("Andrea", updated.getNombre());

        api.delete("123");
        assertEquals(0, api.findAll().size());
        assertThrows(UserNotFoundException.class, () -> api.findByDocumentoIdentidad("123"));
    }

    private User user(String document, String name) {
        return User.builder()
                .nombre(name)
                .apellido("Gomez")
                .email("ana@example.com")
                .documentoIdentidad(document)
                .telefono("3001234567")
                .idRol("CLIENTE")
                .salarioBase(new BigDecimal("2500000.00"))
                .build();
    }

    private static class InMemoryUserRepository implements UserRepository {
        private final List<User> users = new ArrayList<>();
        private long nextId = 1;

        @Override
        public User save(User user) {
            if (user.getIdUsuario() == null) user.setIdUsuario(nextId++);
            users.removeIf(existing -> existing.getIdUsuario().equals(user.getIdUsuario()));
            users.add(user);
            return user;
        }

        @Override
        public List<User> findAll() {
            return List.copyOf(users);
        }

        @Override
        public Optional<User> findByDocumentoIdentidad(String documentoIdentidad) {
            return users.stream().filter(user -> user.getDocumentoIdentidad().equals(documentoIdentidad)).findFirst();
        }

        @Override
        public void delete(User user) {
            users.removeIf(existing -> existing.getIdUsuario().equals(user.getIdUsuario()));
        }
    }
}
