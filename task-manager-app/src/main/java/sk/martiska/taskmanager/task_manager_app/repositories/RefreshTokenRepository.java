package sk.martiska.taskmanager.task_manager_app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.martiska.taskmanager.task_manager_app.domain.entities.RefreshToken;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    Optional<RefreshToken> findByUserId(Long id);

}
