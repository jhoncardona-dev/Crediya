package co.com.crediya.jpa;

import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JPARepositoryAdapter implements UserRepository {
    private final JPARepository users;
    private final RoleJpaRepository roles;

    public JPARepositoryAdapter(JPARepository users, RoleJpaRepository roles) {
        this.users = users;
        this.roles = roles;
    }

    @Override
    public User save(User user) {
        UserData data = user.getIdUsuario() == null
                ? new UserData()
                : users.findById(user.getIdUsuario()).orElseGet(UserData::new);
        data.setNombre(user.getNombre());
        data.setApellido(user.getApellido());
        data.setEmail(user.getEmail());
        data.setDocumentoIdentidad(user.getDocumentoIdentidad());
        data.setTelefono(user.getTelefono());
        data.setSalarioBase(user.getSalarioBase());
        data.setRol(roles.findById(user.getIdRol())
                .orElseThrow(() -> new EntityNotFoundException("Rol no encontrado: " + user.getIdRol())));
        return toDomain(users.save(data));
    }

    @Override
    public List<User> findAll() {
        return users.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<User> findByDocumentoIdentidad(String documentoIdentidad) {
        return users.findByDocumentoIdentidad(documentoIdentidad).map(this::toDomain);
    }

    @Override
    public void delete(User user) {
        users.deleteById(user.getIdUsuario());
    }

    private User toDomain(UserData data) {
        return User.builder()
                .idUsuario(data.getIdUsuario())
                .nombre(data.getNombre())
                .apellido(data.getApellido())
                .email(data.getEmail())
                .documentoIdentidad(data.getDocumentoIdentidad())
                .telefono(data.getTelefono())
                .idRol(data.getRol().getIdRol())
                .salarioBase(data.getSalarioBase())
                .build();
    }
}
