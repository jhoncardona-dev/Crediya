package co.com.crediya.api;

import co.com.crediya.model.role.Role;
import co.com.crediya.model.role.gateways.RoleRepository;
import co.com.crediya.model.user.User;
import co.com.crediya.usecase.user.UserNotFoundException;
import co.com.crediya.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class ApiRest {
    private final UserUseCase userUseCase;
    private final RoleRepository roleRepository;

    @PostMapping(path = "/usuarios", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> create(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userUseCase.create(user));
    }

    @GetMapping("/usuarios")
    public List<User> findAll() {
        return userUseCase.findAll();
    }

    @GetMapping("/usuarios/{documentoIdentidad}")
    public User findByDocumentoIdentidad(@PathVariable("documentoIdentidad") String documentoIdentidad) {
        return userUseCase.findByDocumentoIdentidad(documentoIdentidad);
    }

    @PutMapping(path = "/usuarios/{documentoIdentidad}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public User update(@PathVariable("documentoIdentidad") String documentoIdentidad, @RequestBody User user) {
        return userUseCase.update(documentoIdentidad, user);
    }

    @DeleteMapping("/usuarios/{documentoIdentidad}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("documentoIdentidad") String documentoIdentidad) {
        userUseCase.delete(documentoIdentidad);
    }

    @GetMapping("/roles")
    public List<Role> findRoles() {
        return roleRepository.findAll();
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleUserNotFound(UserNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("mensaje", exception.getMessage()));
    }
}
