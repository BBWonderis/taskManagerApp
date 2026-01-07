package sk.martiska.taskmanager.task_manager_app.domain.dto.inputs;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import sk.martiska.taskmanager.task_manager_app.domain.enums.FileTypes;
import sk.martiska.taskmanager.task_manager_app.domain.enums.TaskStatus;


@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class FileDtoInput {

    private Long id;

    @NotBlank
    private String title;

    private Long parentFolderId;

    private FileTypes fileType;
}
