package sk.martiska.taskmanager.task_manager_app.services.impl;

import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.AuthenticationRequest;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.AuthenticationResponse;
import sk.martiska.taskmanager.task_manager_app.domain.entities.RefreshToken;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.services.AuthenticationService;
import sk.martiska.taskmanager.task_manager_app.services.JwtService;

import java.time.Duration;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserServiceImpl userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthenticationServiceImpl(UserServiceImpl userService, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public String authenticate(AuthenticationRequest userLogin) throws UsernameNotFoundException, BadCredentialsException {
        UserDetails authUser = userService.loadUserByUsername(userLogin.getUsername());

        boolean isAuth = passwordEncoder.matches(userLogin.getPassword(), authUser.getPassword());
        if(!isAuth) throw Problem.valueOf(Status.UNAUTHORIZED, "WRONG PASSWORD");

        return jwtService.generateJwtToken(authUser);
    }

    @Override
    public AuthenticationResponse login(AuthenticationRequest userLogin) throws UsernameNotFoundException, BadCredentialsException{
        return AuthenticationResponse.builder()
                .jwtToken(authenticate(userLogin))
                .username(userLogin.getUsername())
                .build();
    }

    @Override
    public void logoutUser() {
        User user = GeneralMethods.getLoggedInUser(userService);
        jwtService.deleteRefreshToken(user.getId());
    }

    @Override
    public ResponseCookie createRefreshCookie(RefreshToken refreshToken) {
        return ResponseCookie.from("refreshToken", refreshToken.getToken())
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(Duration.ofDays(7))
                .sameSite("Strict")
                .build();

    }
}
