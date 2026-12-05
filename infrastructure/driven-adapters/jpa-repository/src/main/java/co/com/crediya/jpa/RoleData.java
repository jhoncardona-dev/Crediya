package co.com.crediya.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "rol")
@Getter
@Setter
@NoArgsConstructor
public class RoleData {
    @Id
    @Column(name = "id_rol", length = 36)
    private String idRol;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String descripcion;
}
