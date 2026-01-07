package sk.martiska.taskmanager.task_manager_app.services;

import org.springframework.security.core.userdetails.UserDetails;
import sk.martiska.taskmanager.task_manager_app.domain.entities.RefreshToken;

public interface JwtService {
    String generateJwtToken(UserDetails userDetails);
    RefreshToken generateRefreshToken(String username);
    RefreshToken findRefreshTokenByToken(String token);
    RefreshToken findRefreshTokenByUserId(Long userId);
    void deleteRefreshToken(Long id);
    String extractUsername(String token);
    boolean isTokenValid(String token, UserDetails user);
    boolean isRefreshTokenValid(RefreshToken refreshTokenUserInput);



}
