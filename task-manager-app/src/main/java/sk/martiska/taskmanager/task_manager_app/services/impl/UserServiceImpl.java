package sk.martiska.taskmanager.task_manager_app.services.impl;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;
import sk.martiska.taskmanager.task_manager_app.domain.auth.CustomUserDetails;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.UserDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.UserDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.domain.enums.Role;
import sk.martiska.taskmanager.task_manager_app.mappers.impl.UserMapperImpl;
import sk.martiska.taskmanager.task_manager_app.repositories.UserRepository;
import sk.martiska.taskmanager.task_manager_app.services.JwtService;
import sk.martiska.taskmanager.task_manager_app.services.UserService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapperImpl userMapper;


    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapperImpl userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;

    }

    @Override
    public UserDtoOutput createUser(UserDtoInput userData) {
        User user = userMapper.mapFrom(userData);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        user.setRole(Role.USER);
        try{
            return userMapper.mapTo(userRepository.save(user));
        }catch (DataIntegrityViolationException e){
            String msg = e.getRootCause().getMessage();
            if(msg.contains("uk_users_email")){
                throw Problem.valueOf(Status.CONFLICT, "EMAIL IS ALREADY USED");
            }
            if(msg.contains("uk_users_username")){
                throw Problem.valueOf(Status.CONFLICT, "USERNAME ALREADY EXISTS");
            }
            throw Problem.valueOf(Status.NOT_ACCEPTABLE, "PROBLEM IN CREATING USER");
        }
    }

    @Override
    public UserDtoOutput getUser(Long id) {
        return userMapper.mapTo(getRawUser(id));
    }

    @Override
    public UserDtoOutput getUser(String username) {
        return userMapper.mapTo(getRawUser(username));
    }

    @Override
    public void deleteUser() {
        User user = GeneralMethods.getLoggedInUser(this);
        userRepository.deleteById(user.getId());
    }

    @Override
    public List<UserDtoOutput> getAllUsers() {
        return userRepository.findAll().stream().map(userMapper::mapTo).collect(Collectors.toList());
    }

    @Override
    public UserDtoOutput updateUser(UserDtoInput userData) {
        User user = userMapper.mapFrom(userData);
        return userMapper.mapTo(userRepository.save(user));
    }

    @Override
    public User getRawUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> Problem.valueOf(Status.NOT_FOUND, "USER NOT FOUND"));
    }

    @Override
    public User getRawUser(String username) {
        return userRepository.getByUsername(username)
                .orElseThrow(() -> Problem.valueOf(Status.NOT_FOUND, "USER NOT FOUND"));
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return new CustomUserDetails(getRawUser(username));
    }
}
