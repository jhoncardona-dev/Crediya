package co.com.crediya.model.role.gateways;

import co.com.crediya.model.role.Role;

import java.util.List;

public interface RoleRepository {
    List<Role> findAll();
}
