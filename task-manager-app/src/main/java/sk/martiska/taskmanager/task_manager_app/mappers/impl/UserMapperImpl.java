package sk.martiska.taskmanager.task_manager_app.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.UserDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.UserDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.mappers.Mapper;

@Component
public class UserMapperImpl implements Mapper<User, UserDtoInput, UserDtoOutput> {
    private final ModelMapper modelMapper;

    @Autowired
    public UserMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public User mapFrom(UserDtoInput userDtoInput) {
        return modelMapper.map(userDtoInput, User.class);
    }

    @Override
    public UserDtoOutput mapTo(User userEntity) {
        return UserDtoOutput.builder()
                .id(userEntity.getId())
                .name(userEntity.getName())
                .surname(userEntity.getSurname())
                .username(userEntity.getUsername())
                .email(userEntity.getEmail())
                .createdTasksId(userEntity.getCreatedTasks().stream().map(Task::getId).toList())
                .editableTasksId(userEntity.getEditableTasks().stream().map(Task::getId).toList())
                .role(userEntity.getRole())
                .build();
    }

    @Override
    public User update(User newData, User user) {
        if (newData.getName() != null) {
            user.setName(newData.getName());
        }

        if (newData.getSurname() != null) {
            user.setSurname(newData.getSurname());
        }

        if (newData.getEmail() != null) {
            user.setEmail(newData.getEmail());
        }

        if (newData.getUsername() != null) {
            user.setUsername(newData.getUsername());
        }

        if (newData.getPassword() != null) {
            user.setPassword(newData.getPassword());
        }

        if (newData.getBirthDate() != null) {
            user.setBirthDate(newData.getBirthDate());
        }

        if (newData.getRole() != null) {
            user.setRole(newData.getRole());
        }
        return user;
    }
}
