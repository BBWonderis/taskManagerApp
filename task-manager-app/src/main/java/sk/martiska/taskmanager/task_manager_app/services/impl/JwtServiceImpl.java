package sk.martiska.taskmanager.task_manager_app.services.impl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;
import sk.martiska.taskmanager.task_manager_app.domain.entities.RefreshToken;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.repositories.RefreshTokenRepository;
import sk.martiska.taskmanager.task_manager_app.services.JwtService;
import sk.martiska.taskmanager.task_manager_app.services.UserService;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;
import java.util.function.Function;

@Service
public class JwtServiceImpl implements JwtService {

    private final SecretKey secretKey;
    private final int jwtExpiryTime;
    private final int refreshTokenExpiryTime;
    private final UserService userService;
    private final RefreshTokenRepository refreshTokenRepository;


    public JwtServiceImpl(@Value("${jwt.secret}") String secret, @Value("${jwt.tokenExpiryTime}") int jwtExpiryTime, @Value("${jwt.refreshTokenExpiryTimeSecs}") int refreshTokenExpiryTime, UserService userService, RefreshTokenRepository refreshTokenRepository) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());
        this.jwtExpiryTime = jwtExpiryTime;
        this.refreshTokenExpiryTime = refreshTokenExpiryTime;
        this.userService = userService;
        this.refreshTokenRepository = refreshTokenRepository;

    }

    @Override
    public String generateJwtToken(UserDetails userDetails) {
        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(new Date().getTime() + jwtExpiryTime))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    @Override
    public boolean isTokenValid(String token, UserDetails user) {
        final String username = extractUsername(token);
        return !isTokenExpired(token) && username.equals(user.getUsername());
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    @Override
    public RefreshToken generateRefreshToken(String username) {
        User user = userService.getRawUser(username);
        String refreshTokenValue = UUID.randomUUID().toString();
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(refreshTokenValue)
                .expiresAt(LocalDateTime.now().plusSeconds(refreshTokenExpiryTime))
                .build();
        try{
            return refreshTokenRepository.save(refreshToken);
        } catch (Exception e) {
            refreshTokenRepository.delete(refreshTokenRepository.findByUserId(user.getId()).get());
            return refreshTokenRepository.save(refreshToken);
        }

    }

    @Override
    public boolean isRefreshTokenValid(RefreshToken refreshTokenUserInput) {
        return !refreshTokenUserInput.getExpiresAt().isBefore(LocalDateTime.now());
    }

    @Override
    public RefreshToken findRefreshTokenByToken(String token) {
        return refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> Problem.valueOf(Status.NOT_FOUND, "REFRESH TOKEN NOT FOUND"));
    }

    @Override
    public void deleteRefreshToken(Long id) {
        refreshTokenRepository.deleteById(id);
    }

    @Override
    public RefreshToken findRefreshTokenByUserId(Long userId) {
        return refreshTokenRepository.findByUserId(userId)
                .orElseThrow(() -> (Problem.valueOf(Status.NOT_FOUND, "USER REFESH TOKEN DOESN'T EXIST")));
    }
}
