package sk.martiska.taskmanager.task_manager_app.controllers;

import org.springframework.web.bind.annotation.*;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.FileDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.FolderDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.TaskDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.FolderDtoOutput;
import sk.martiska.taskmanager.task_manager_app.services.FolderService;

@RestController
public class FolderController {
    private final FolderService folderService;

    public FolderController(FolderService folderService) {
        this.folderService = folderService;
    }

    @PostMapping("folders")
    public FolderDtoOutput createFolder(@RequestBody FolderDtoInput folderData){
        return folderService.createFolder(folderData);
    }

    @GetMapping("folders/{id}")
    public FolderDtoOutput getFolder(@PathVariable Long id){
        return folderService.getFolder(id);
    }

    @PatchMapping("folders/{folderId}")
    public FolderDtoOutput addFileToFolder(@PathVariable Long folderId, @RequestBody FileDtoInput fileData){
        return folderService.addFileToFolder(folderId, fileData.getId(), fileData.getFileType());
    }

    @DeleteMapping("folders/{id}")
    public void deleteFolder(@PathVariable Long id){
        folderService.deleteFolder(id);
    }


}
