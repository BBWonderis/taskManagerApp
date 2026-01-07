package sk.martiska.taskmanager.task_manager_app.services;

import org.springframework.http.ResponseCookie;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.AuthenticationRequest;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.AuthenticationResponse;
import sk.martiska.taskmanager.task_manager_app.domain.entities.RefreshToken;

public interface AuthenticationService {
    String authenticate(AuthenticationRequest userLogin);
    AuthenticationResponse login(AuthenticationRequest userLogin);
    void logoutUser();
    ResponseCookie createRefreshCookie(RefreshToken refreshToken);
}
