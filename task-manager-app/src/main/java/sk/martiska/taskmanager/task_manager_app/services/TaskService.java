package sk.martiska.taskmanager.task_manager_app.services;

import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.TaskDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.TaskDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;

import java.util.List;

public interface TaskService {
    TaskDtoOutput createTask(TaskDtoInput taskData);
    TaskDtoOutput saveTask(Task task);
    List<TaskDtoOutput> getAllUserTasks();
    TaskDtoOutput getTask(Long id);
    TaskDtoOutput editTask(TaskDtoInput newData, Long id);
    void deleteTask(Long id);
    Task getRawTask(Long id);

}
