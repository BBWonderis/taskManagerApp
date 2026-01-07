package sk.martiska.taskmanager.task_manager_app.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "folders")
@AllArgsConstructor
@NoArgsConstructor
@Data
@SuperBuilder
public class Folder extends File{

    @ManyToOne
    @JoinColumn(name = "parent_folder")
    private Folder parentFolder;

    @OneToMany(mappedBy = "parentFolder")
    private List<File> children = new ArrayList<>();
}
