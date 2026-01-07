package sk.martiska.taskmanager.task_manager_app.domain.dto.inputs;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Folder;


@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
public class FolderDtoInput extends FileDtoInput{
}
