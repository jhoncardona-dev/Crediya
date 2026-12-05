package co.com.crediya.jpa;

import co.com.crediya.model.role.Role;
import co.com.crediya.model.role.gateways.RoleRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoleRepositoryAdapter implements RoleRepository {
    private final RoleJpaRepository roles;

    public RoleRepositoryAdapter(RoleJpaRepository roles) {
        this.roles = roles;
    }

    @Override
    public List<Role> findAll() {
        return roles.findAll().stream()
                .map(role -> Role.builder()
                        .idRol(role.getIdRol())
                        .nombre(role.getNombre())
                        .descripcion(role.getDescripcion())
                        .build())
                .toList();
    }
}
