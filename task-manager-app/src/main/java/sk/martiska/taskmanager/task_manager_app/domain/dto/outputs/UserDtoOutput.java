package sk.martiska.taskmanager.task_manager_app.domain.dto.outputs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import sk.martiska.taskmanager.task_manager_app.domain.entities.RefreshToken;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;
import sk.martiska.taskmanager.task_manager_app.domain.enums.Role;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDtoOutput {
    @NotNull
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String surname;

    @NotBlank
    private String username;

    @NotBlank
    private String email;

    @NotBlank
    private Role role;

    private List<Long> editableTasksId = new ArrayList<>();

    private List<Long> createdTasksId = new ArrayList<>();

    private String jwtToken;

}
