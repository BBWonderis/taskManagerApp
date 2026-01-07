package sk.martiska.taskmanager.task_manager_app.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.UserDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.UserDtoOutput;
import sk.martiska.taskmanager.task_manager_app.services.JwtService;
import sk.martiska.taskmanager.task_manager_app.services.UserService;
import java.util.List;

@CrossOrigin
@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService, JwtService jwtService) {
        this.userService = userService;
    }

    @GetMapping("users/{id}")
    public ResponseEntity<UserDtoOutput> getUserById(@PathVariable Long id){

        return new ResponseEntity<>(userService.getUser(id), HttpStatus.OK);
    }

    @GetMapping("users")
    public List<UserDtoOutput> getAllUsers(){

        return userService.getAllUsers();
    }

    @GetMapping("users/search")
    public ResponseEntity<UserDtoOutput> getUserByUsername(@RequestParam String username){

        return new ResponseEntity<>(userService.getUser(username), HttpStatus.OK);
    }

    @PatchMapping("users")
    public ResponseEntity<UserDtoOutput> updateUser(@RequestBody UserDtoInput newData){

        return new ResponseEntity<>(userService.updateUser(newData), HttpStatus.OK);
    }

    @DeleteMapping("users")
    public void deleteUser() {

        userService.deleteUser();
    }

}
