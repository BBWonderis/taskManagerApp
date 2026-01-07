package sk.martiska.taskmanager.task_manager_app.controllers;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;
import sk.martiska.taskmanager.task_manager_app.domain.auth.CustomUserDetails;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.AuthenticationRequest;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.UserDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.AuthenticationResponse;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.UserDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.RefreshToken;
import sk.martiska.taskmanager.task_manager_app.repositories.RefreshTokenRepository;
import sk.martiska.taskmanager.task_manager_app.services.AuthenticationService;
import sk.martiska.taskmanager.task_manager_app.services.JwtService;
import sk.martiska.taskmanager.task_manager_app.services.UserService;

@Slf4j
@RestController
public class AuthenticationController {
    private final AuthenticationService authenticationService;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthenticationController(AuthenticationService authenticationService, RefreshTokenRepository refreshTokenRepository, JwtService jwtService, UserService userService) {
        this.authenticationService = authenticationService;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDtoOutput> createUser(@RequestBody @Valid UserDtoInput userInput){
        UserDtoOutput savedUser = userService.createUser(userInput);
        UserDetails userDetails = new CustomUserDetails(userService.getRawUser(savedUser.getId()));
        savedUser.setJwtToken(jwtService.generateJwtToken(userDetails));
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    ResponseEntity<AuthenticationResponse> authLogin(
            @RequestBody AuthenticationRequest userLogin, HttpServletResponse response){


        AuthenticationResponse authResponse = authenticationService.login(userLogin);
        RefreshToken refreshToken = jwtService.generateRefreshToken(userLogin.getUsername());
        response.addHeader(
                HttpHeaders.SET_COOKIE, authenticationService.createRefreshCookie(refreshToken).toString());
        return new ResponseEntity<>(authResponse, HttpStatus.ACCEPTED);


    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponse> refresh(
            @CookieValue("refreshToken") String requestToken, HttpServletResponse response){
        
        RefreshToken refreshToken = jwtService.findRefreshTokenByToken(requestToken);
        if(!jwtService.isRefreshTokenValid(refreshToken)){
            jwtService.deleteRefreshToken(refreshToken.getId());
            throw Problem.valueOf(Status.NOT_ACCEPTABLE, "REFRESH TOKEN HAS EXPIRED");
        }


        jwtService.deleteRefreshToken(refreshToken.getId());
        UserDetails userDetails = new CustomUserDetails(refreshToken.getUser());
        String jwtToken = jwtService.generateJwtToken(userDetails);
        RefreshToken newRefreshToken = jwtService.generateRefreshToken(userDetails.getUsername());

        response.addHeader(HttpHeaders.SET_COOKIE,
                authenticationService.createRefreshCookie(newRefreshToken).toString());

        AuthenticationResponse authResponse = AuthenticationResponse.builder()
                .username(userDetails.getUsername())
                .jwtToken(jwtToken)
                .build();

        return new ResponseEntity<>(authResponse, HttpStatus.ACCEPTED);
    }

    @PostMapping("/logout_user")
    public void logoutUser(){
        authenticationService.logoutUser();
    }

    @GetMapping("/isvalid")
    public HttpStatus checkUserAccess(){
        return HttpStatus.OK;
    }
}
