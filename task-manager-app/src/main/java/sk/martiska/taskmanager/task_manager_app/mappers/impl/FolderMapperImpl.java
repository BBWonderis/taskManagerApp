package sk.martiska.taskmanager.task_manager_app.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import sk.martiska.taskmanager.task_manager_app.domain.dto.inputs.FolderDtoInput;
import sk.martiska.taskmanager.task_manager_app.domain.dto.outputs.FolderDtoOutput;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Folder;
import sk.martiska.taskmanager.task_manager_app.mappers.Mapper;

@Component
public class FolderMapperImpl implements Mapper<Folder, FolderDtoInput, FolderDtoOutput> {
    ModelMapper modelMapper;

    public FolderMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Folder mapFrom(FolderDtoInput dtoInput) {
        return modelMapper.map(dtoInput, Folder.class);
    }

    @Override
    public FolderDtoOutput mapTo(Folder entity) {
        return modelMapper.map(entity, FolderDtoOutput.class);
    }

    @Override
    public Folder update(Folder newData, Folder entity) {
        if (newData.getTitle() != null) {
            entity.setTitle(newData.getTitle());
        }

        if (newData.getParentFolder() != null) {
            entity.setParentFolder(newData.getParentFolder());
        }

        if (newData.getChildren() != null) {
            entity.setChildren(newData.getChildren());
        }

        return entity;
    }

}
