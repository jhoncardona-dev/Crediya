package co.com.crediya.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JPARepository extends JpaRepository<UserData, Long> {
    Optional<UserData> findByDocumentoIdentidad(String documentoIdentidad);
}
