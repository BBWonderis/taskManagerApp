package sk.martiska.taskmanager.task_manager_app.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.TaskDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.TaskDtoOutput;
import sk.martiska.taskmanager.task_manager_app.mappers.impl.TaskMapperImpl;
import sk.martiska.taskmanager.task_manager_app.services.TaskService;

import java.util.List;

@RestController
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService, TaskMapperImpl taskMapper) {
        this.taskService = taskService;
    }

    @PostMapping("tasks")
    public ResponseEntity<TaskDtoOutput> createTask(@RequestBody TaskDtoInput task){

        return new ResponseEntity<>(taskService.createTask(task), HttpStatus.CREATED);
    }

    @GetMapping("tasks/{id}")
    public ResponseEntity<TaskDtoOutput> getTask(@PathVariable Long id){

        return new ResponseEntity<>(taskService.getTask(id), HttpStatus.OK);
    }

    @PatchMapping("tasks/{id}")
    public ResponseEntity<TaskDtoOutput> editTask(@RequestBody TaskDtoInput editedTask, @PathVariable Long id){

        return new ResponseEntity<>(taskService.editTask(editedTask, id), HttpStatus.OK);
    }

    @GetMapping("tasks")
    public List<TaskDtoOutput> getAllUserEditableTasks(){
        return taskService.getAllUserTasks();
    }

    @DeleteMapping("tasks/{id}")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }
}

