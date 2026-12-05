package co.com.crediya.jpa;

import co.com.crediya.model.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class JPARepositoryAdapterTest {
    @Mock
    private JPARepository users;

    @Mock
    private RoleJpaRepository roles;

    private JPARepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        adapter = new JPARepositoryAdapter(users, roles);
    }

    @Test
    void savesUserAndMapsItsRole() {
        RoleData role = new RoleData();
        role.setIdRol("CLIENTE");
        role.setNombre("Cliente");
        when(roles.findById("CLIENTE")).thenReturn(Optional.of(role));
        when(users.save(any(UserData.class))).thenAnswer(invocation -> {
            UserData data = invocation.getArgument(0);
            data.setIdUsuario(7L);
            return data;
        });

        User saved = adapter.save(User.builder()
                .nombre("Ana")
                .apellido("Gomez")
                .email("ana@example.com")
                .documentoIdentidad("123")
                .telefono("3001234567")
                .idRol("CLIENTE")
                .salarioBase(new BigDecimal("2500000.00"))
                .build());

        assertEquals(7L, saved.getIdUsuario());
        assertEquals("123", saved.getDocumentoIdentidad());
        assertEquals("CLIENTE", saved.getIdRol());
    }
}
