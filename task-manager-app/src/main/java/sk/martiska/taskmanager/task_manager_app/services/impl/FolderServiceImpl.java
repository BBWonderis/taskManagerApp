package sk.martiska.taskmanager.task_manager_app.services.impl;

import org.springframework.stereotype.Service;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.FolderDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.FolderDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.File;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Folder;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.domain.enums.FileTypes;
import sk.martiska.taskmanager.task_manager_app.mappers.impl.FolderMapperImpl;
import sk.martiska.taskmanager.task_manager_app.repositories.FolderRepository;
import sk.martiska.taskmanager.task_manager_app.repositories.TaskRepository;
import sk.martiska.taskmanager.task_manager_app.repositories.UserRepository;
import sk.martiska.taskmanager.task_manager_app.services.FolderService;
import sk.martiska.taskmanager.task_manager_app.services.TaskService;
import sk.martiska.taskmanager.task_manager_app.services.UserService;

@Service
public class FolderServiceImpl implements FolderService {
    private final FolderRepository folderRepository;
    private final FolderMapperImpl folderMapper;
    private final UserService userService;
    private final TaskService taskService;

    public FolderServiceImpl(FolderRepository folderRepository, FolderMapperImpl folderMapper, UserRepository userRepository, UserService userService, TaskRepository taskRepository, TaskService taskService) {
        this.folderRepository = folderRepository;
        this.folderMapper = folderMapper;
        this.userService = userService;
        this.taskService = taskService;
    }

    @Override
    public FolderDtoOutput createFolder(FolderDtoInput folderData) {
        Folder folder = folderMapper.mapFrom(folderData);
        User owner = GeneralMethods.getLoggedInUser(userService);
        folder.setCreatedBy(owner);
        folder.setFileType(FileTypes.FOLDER);
        return folderMapper.mapTo(folderRepository.save(folder));
    }

    @Override
    public FolderDtoOutput getFolder(Long id) {
        User owner = GeneralMethods.getLoggedInUser(userService);
        Folder folder = getRawFolder(id);
        GeneralMethods.checkUserCreatedThisFile(owner, folder);
        return folderMapper.mapTo(folder);
    }

    @Override
    public FolderDtoOutput addFileToFolder(Long FolderId, Long fileId, FileTypes fileType) {
        User owner = GeneralMethods.getLoggedInUser(userService);
        Folder folder = getRawFolder(FolderId);
        GeneralMethods.checkUserCreatedThisFile(owner, folder);

        File file;
        if(fileType.equals(FileTypes.FOLDER)){
            file = getRawFolder(fileId);

        }
        else{
            file = taskService.getRawTask(fileId);
        }
        GeneralMethods.checkUserCreatedThisFile(owner, file);

        if(checkCircularHierarchy(folder, file.getParentFolder())){
            throw Problem.valueOf(Status.CONFLICT, "CIRCULAR HIERARCHY");
        }
        else{
            file.setParentFolder(folder);
            if(fileType.equals(FileTypes.FOLDER)){
                folderRepository.save((Folder) file);
            }
            else{
                taskService.saveTask((Task) file);
            }
        }
        folder.getChildren().add(file);


        return folderMapper.mapTo(folderRepository.save(folder));
    }

    private boolean checkCircularHierarchy(Folder folder, Folder parentFolder){
        if(parentFolder == null) return false;
        if(parentFolder.equals(folder)) return true;
        return checkCircularHierarchy(folder, parentFolder.getParentFolder());
    }

    @Override
    public void deleteFolder(Long id) {
        Folder folder = getRawFolder(id);
        User owner = GeneralMethods.getLoggedInUser(userService);
        GeneralMethods.checkUserCreatedThisFile(owner, folder);
        deleteRec(folder);
    }

    private void deleteRec(File file){
        if(file == null) return;
        if(file.getFileType().equals(FileTypes.TASK)){
            taskService.deleteTask(file.getId());
            return;
        }

        for(File child : ((Folder) file).getChildren()){
            deleteRec(child);
        }
        folderRepository.delete((Folder) file);
    }

    @Override
    public Folder getRawFolder(Long id) {
        return folderRepository.findById(id)
                .orElseThrow(() -> Problem.valueOf(Status.NOT_FOUND, "FOLDER NOT FOUND"));
    }
}
