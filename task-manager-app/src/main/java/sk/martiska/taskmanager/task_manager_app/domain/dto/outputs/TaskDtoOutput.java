package sk.martiska.taskmanager.task_manager_app.domain.dto.outputs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Folder;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.domain.enums.FileTypes;
import sk.martiska.taskmanager.task_manager_app.domain.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TaskDtoOutput {

    private Long id;

    @NotBlank
    private String title;

    private Long parentFileId;

    private Long createdById;


    private TaskStatus status;

    private LocalDateTime createdAt;

    private FileTypes fileType;

}
