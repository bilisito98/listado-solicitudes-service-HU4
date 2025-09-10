package co.com.crediya.solicitudes.infrastructure.adapter;

import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.AuthRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.entity.UserEntity;
import co.com.crediya.solicitudes.infrastructure.mapper.UserMapper;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class AuthRepositoryAdapter implements AuthRepositoryPort {

    private final R2dbcEntityTemplate template;
    private final UserMapper userMapper;

    public AuthRepositoryAdapter(R2dbcEntityTemplate template, UserMapper userMapper) {
        this.template = template;
        this.userMapper = userMapper;
    }

    @Override
    public Mono<User> findByCorreo(String correo) {
        return template
                .select(Query.query(Criteria.where("email").is(correo)), UserEntity.class)
                .singleOrEmpty()
                .map(userMapper::toDomain);
    }
}
