package co.com.crediya.jpa;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DefaultRolesInitializer {
    @Bean
    ApplicationRunner initializeDefaultRoles(RoleJpaRepository roles) {
        return args -> {
            createIfMissing(roles, "CLIENTE", "Cliente", "Usuario solicitante de productos de crédito");
            createIfMissing(roles, "ADMIN", "Administrador", "Administrador del microservicio");
        };
    }

    private void createIfMissing(RoleJpaRepository roles, String id, String name, String description) {
        if (!roles.existsById(id)) {
            RoleData role = new RoleData();
            role.setIdRol(id);
            role.setNombre(name);
            role.setDescripcion(description);
            roles.save(role);
        }
    }
}
