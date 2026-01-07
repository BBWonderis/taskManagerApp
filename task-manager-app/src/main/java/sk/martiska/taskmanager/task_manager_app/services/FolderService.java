package sk.martiska.taskmanager.task_manager_app.services;

import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.FolderDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.FolderDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Folder;
import sk.martiska.taskmanager.task_manager_app.domain.enums.FileTypes;

public interface FolderService {
    FolderDtoOutput createFolder(FolderDtoInput folderData);
    FolderDtoOutput getFolder(Long id);
    FolderDtoOutput addFileToFolder(Long FolderId, Long fileId, FileTypes fileType);
    void deleteFolder(Long id);
    Folder getRawFolder(Long id);
}
