package co.com.crediya.solicitudes.infrastructure.adapter;

import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.entity.UserEntity;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.Set;

@Repository
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final R2dbcEntityTemplate template;

    public UserRepositoryAdapter(R2dbcEntityTemplate template) {
        this.template = template;
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return template.selectOne(
                Query.query(Criteria.where("email").is(email)),
                UserEntity.class
        ).map(this::toDomain);
    }

    @Override
    public Mono<User> findById(Long id) {
        return template.selectOne(
                Query.query(Criteria.where("id").is(id)),
                UserEntity.class
        ).map(this::toDomain);
    }

    @Override
    public Mono<User> save(User user) {
        UserEntity entity = toEntity(user);
        return template.insert(UserEntity.class)
                .using(entity)
                .map(this::toDomain);
    }

    private User toDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getEmail(),
                entity.getPasswordHash(),
                Set.of(entity.getRoles().split(","))
        );
    }

    private UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setEmail(user.getEmail());
        entity.setPasswordHash(user.getPasswordHash());
        entity.setRoles(String.join(",", user.getRoles()));
        return entity;
    }
}
