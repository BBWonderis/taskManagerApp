package sk.martiska.taskmanager.task_manager_app.services.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;
import sk.martiska.taskmanager.task_manager_app.domain.entities.File;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.repositories.UserRepository;
import sk.martiska.taskmanager.task_manager_app.services.UserService;


public class GeneralMethods {

    static User getLoggedInUser(UserService userService){
        return userService.getRawUser(SecurityContextHolder.getContext().getAuthentication().getName());

    }

    static void checkUserCreatedThisFile(User owner, File file){
        if(!file.getCreatedBy().equals(owner)){
            throw Problem.valueOf(Status.FORBIDDEN, "USER DON'T HAVE ACCESS TO THIS TASK");
        }
    }


}
