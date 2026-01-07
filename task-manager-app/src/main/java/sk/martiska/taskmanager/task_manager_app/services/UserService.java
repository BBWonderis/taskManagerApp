package sk.martiska.taskmanager.task_manager_app.services;

import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.UserDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.UserDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;

import java.util.List;

public interface UserService {
    UserDtoOutput createUser(UserDtoInput userData);
    UserDtoOutput updateUser(UserDtoInput userData);
    UserDtoOutput getUser(Long id);
    UserDtoOutput getUser(String username);
    void deleteUser();
    List<UserDtoOutput> getAllUsers();
    User getRawUser(Long id);
    User getRawUser(String username);


}