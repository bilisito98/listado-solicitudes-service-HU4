package co.com.crediya.solicitudes.infrastructure.adapter;

import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.mapper.UserMapper;
import co.com.crediya.solicitudes.infrastructure.repository.SpringUserReactiveRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final SpringUserReactiveRepository repository;
    private final UserMapper mapper;

    public UserRepositoryAdapter(SpringUserReactiveRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return repository.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    public Mono<User> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Mono<User> save(User user) {
        return repository.save(mapper.toEntity(user)).map(mapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
