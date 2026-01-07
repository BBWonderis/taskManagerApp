package sk.martiska.taskmanager.task_manager_app.services.impl;

import org.springframework.stereotype.Service;
import org.zalando.problem.Problem;
import org.zalando.problem.Status;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.TaskDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.TaskDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;
import sk.martiska.taskmanager.task_manager_app.domain.entities.User;
import sk.martiska.taskmanager.task_manager_app.domain.enums.FileTypes;
import sk.martiska.taskmanager.task_manager_app.domain.enums.TaskStatus;
import sk.martiska.taskmanager.task_manager_app.mappers.impl.TaskMapperImpl;
import sk.martiska.taskmanager.task_manager_app.repositories.TaskRepository;
import sk.martiska.taskmanager.task_manager_app.repositories.UserRepository;
import sk.martiska.taskmanager.task_manager_app.services.TaskService;
import sk.martiska.taskmanager.task_manager_app.services.UserService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;
    private final TaskMapperImpl taskMapper;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository, UserService userService, TaskMapperImpl taskMapper) {
        this.taskRepository = taskRepository;
        this.userService = userService;
        this.taskMapper = taskMapper;
    }

    private void checkIfUserCanEditThisTask(User user, Task task){
        if(!task.getTaskEditors().contains(user)){
            throw Problem.valueOf(Status.FORBIDDEN, "USER DON'T HAVE ACCESS TO THIS TASK");
        }
    }

    @Override
    public TaskDtoOutput createTask(TaskDtoInput taskData) {

        User owner = GeneralMethods.getLoggedInUser(userService);
        Task task = taskMapper.mapFrom(taskData);

        task.setCreatedAt(LocalDateTime.now());
        task.setStatus(TaskStatus.INPROGRESS);
        task.setCreatedBy(owner);
        task.setTitle(task.getTitle());
        task.getTaskEditors().add(owner);
        task.setFileType(FileTypes.TASK);
        owner.getCreatedTasks().add(task);

        return taskMapper.mapTo(taskRepository.save(task));

    }

    @Override
    public TaskDtoOutput getTask(Long id) {
        User owner = GeneralMethods.getLoggedInUser(userService);
        Task task = getRawTask(id);

        GeneralMethods.checkUserCreatedThisFile(owner, task);

        return taskMapper.mapTo(task);

    }

    @Override
    public TaskDtoOutput editTask(TaskDtoInput newData, Long id) {
        User owner = GeneralMethods.getLoggedInUser(userService);
        Task task = getRawTask(id);

        checkIfUserCanEditThisTask(owner, task);

        return taskMapper.mapTo(
                taskRepository.save(taskMapper.update(
                        taskMapper.mapFrom(newData), task)));
    }

    @Override
    public List<TaskDtoOutput> getAllUserTasks() {

        return GeneralMethods.getLoggedInUser(userService).getEditableTasks()
                .stream().map(taskMapper::mapTo).collect(Collectors.toList());
    }

    @Override
    public void deleteTask(Long id) {
        Task task = getRawTask(id);
        User owner = GeneralMethods.getLoggedInUser(userService);
        GeneralMethods.checkUserCreatedThisFile(owner, task);
        taskRepository.delete(task);
    }

    @Override
    public Task getRawTask(Long id) {
        return taskRepository.findById(id).orElseThrow(()
                -> Problem.valueOf(Status.NOT_FOUND, "TASK NOT FOUND"));
    }

    @Override
    public TaskDtoOutput saveTask(Task task) {
        return taskMapper.mapTo(taskRepository.save(task));
    }
}
