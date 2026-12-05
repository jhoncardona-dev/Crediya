package co.com.crediya.usecase.user;

import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserUseCaseTest {
    private final InMemoryUserRepository repository = new InMemoryUserRepository();
    private final UserUseCase useCase = new UserUseCase(repository);

    @BeforeEach
    void setUp() {
        repository.users.clear();
        repository.nextId = 1L;
    }

    @Test
    void createsAndListsUsers() {
        User created = useCase.create(user("123"));

        assertEquals(1L, created.getIdUsuario());
        assertEquals("123", useCase.findAll().getFirst().getDocumentoIdentidad());
    }

    @Test
    void findsUserByIdentityDocument() {
        useCase.create(user("123"));

        assertEquals("Ana", useCase.findByDocumentoIdentidad("123").getNombre());
    }

    @Test
    void updatesUserWithoutChangingIdentityDocumentOrPrimaryKey() {
        User created = useCase.create(user("123"));
        User changes = user("ignored");
        changes.setNombre("Andrea");

        User updated = useCase.update("123", changes);

        assertEquals(created.getIdUsuario(), updated.getIdUsuario());
        assertEquals("123", updated.getDocumentoIdentidad());
        assertEquals("Andrea", updated.getNombre());
    }

    @Test
    void deletesUserByIdentityDocument() {
        useCase.create(user("123"));

        useCase.delete("123");

        assertEquals(0, useCase.findAll().size());
    }

    @Test
    void reportsMissingUser() {
        assertThrows(UserNotFoundException.class, () -> useCase.findByDocumentoIdentidad("999"));
    }

    private User user(String document) {
        return User.builder()
                .nombre("Ana")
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
        private long nextId = 1L;

        @Override
        public User save(User user) {
            if (user.getIdUsuario() == null) {
                user.setIdUsuario(nextId++);
            }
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
