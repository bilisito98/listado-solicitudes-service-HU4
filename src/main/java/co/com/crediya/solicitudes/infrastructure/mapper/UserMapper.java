package co.com.crediya.solicitudes.infrastructure.mapper;

import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.infrastructure.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class UserMapper {

    public User toDomain(UserEntity entity) {
        if (entity == null) return null;

        User domain = new User();
        domain.setId(entity.getId());
        domain.setNombres(entity.getNombres());
        domain.setApellidos(entity.getApellidos());
        domain.setFechaNacimiento(entity.getFechaNacimiento());
        domain.setDireccion(entity.getDireccion());
        domain.setTelefono(entity.getTelefono());
        domain.setEmail(entity.getEmail());
        domain.setSalarioBase(entity.getSalarioBase());
        domain.setPasswordHash(entity.getPasswordHash());

        if (entity.getRoles() != null && !entity.getRoles().isBlank()) {
            Set<String> roles = new HashSet<>();
            for (String rol : entity.getRoles().split(",")) {
                if (!rol.isBlank()) {
                    roles.add(rol.trim());
                }
            }
            domain.setRoles(roles);
        }

        return domain;
    }

    public UserEntity toEntity(User domain) {
        if (domain == null) return null;

        UserEntity entity = new UserEntity();
        entity.setId(domain.getId());
        entity.setNombres(domain.getNombres());
        entity.setApellidos(domain.getApellidos());
        entity.setFechaNacimiento(domain.getFechaNacimiento());
        entity.setDireccion(domain.getDireccion());
        entity.setTelefono(domain.getTelefono());
        entity.setEmail(domain.getEmail());
        entity.setSalarioBase(domain.getSalarioBase());
        entity.setPasswordHash(domain.getPasswordHash());

        if (domain.getRoles() != null && !domain.getRoles().isEmpty()) {
            entity.setRoles(String.join(",", domain.getRoles()));
        }

        return entity;
    }
}
