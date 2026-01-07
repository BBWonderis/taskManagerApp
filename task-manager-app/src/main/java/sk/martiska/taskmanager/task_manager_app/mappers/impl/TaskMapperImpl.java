package sk.martiska.taskmanager.task_manager_app.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.TaskDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.TaskDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;
import sk.martiska.taskmanager.task_manager_app.mappers.Mapper;

@Component
public class TaskMapperImpl implements Mapper<Task, TaskDtoInput, TaskDtoOutput> {
    ModelMapper modelMapper;

    public TaskMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Task mapFrom(TaskDtoInput taskDtoInput) {
        return modelMapper.map(taskDtoInput, Task.class);
    }

    @Override
    public TaskDtoOutput mapTo(Task taskEntity) {
        return TaskDtoOutput.builder()
                .id(taskEntity.getId())
                .title(taskEntity.getTitle())
                .status(taskEntity.getStatus())
                .createdAt(taskEntity.getCreatedAt())
                .parentFileId(taskEntity.getParentFolder() == null ? null : taskEntity.getId())
                .createdById(taskEntity.getCreatedBy().getId())
                .fileType(taskEntity.getFileType())
                .build();
    }

    @Override
    public Task update(Task newData, Task entity) {
        if (newData.getTitle() != null) {
            entity.setTitle(newData.getTitle());
        }
        if (newData.getParentFolder() != null) {
            entity.setParentFolder(newData.getParentFolder());
        }

        if (newData.getStatus() != null) {
            entity.setStatus(newData.getStatus());
        }

        if (newData.getCompletedAt() != null) {
            entity.setCompletedAt(newData.getCompletedAt());
        }
        if (newData.getCompletedBy() != null) {
            entity.setCompletedBy(newData.getCompletedBy());
        }
        if (newData.getTaskEditors() != null) {
            entity.setTaskEditors(newData.getTaskEditors());
        }

        return entity;
    }

}
