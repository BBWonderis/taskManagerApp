package sk.martiska.taskmanager.task_manager_app.domain.dto.inputs;


import jakarta.validation.constraints.NotBlank;
import lombok.*;


@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
public class TaskDtoInput extends FileDtoInput{};
