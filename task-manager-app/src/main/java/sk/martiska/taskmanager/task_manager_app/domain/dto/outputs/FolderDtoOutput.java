package sk.martiska.taskmanager.task_manager_app.domain.dto.outputs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Folder;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.domain.enums.FileTypes;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FolderDtoOutput {
    private Long id;

    private String title;

    private Long createdById;

    private Long parentFolderId;

    private List<Long> childrenId = new ArrayList<>();

    private FileTypes fileType;
}
