package sk.martiska.taskmanager.task_manager_app.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import sk.martiska.taskmanager.task_manager_app.domain.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Data
@SuperBuilder
public class Task extends File{

    @Column(nullable = false)
    private TaskStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime completedAt;

    @OneToOne
    @JoinColumn(name = "completed_by")
    private User completedBy;

    @ManyToMany
    @JoinTable(
            name = "task_editors",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> taskEditors = new ArrayList<>();
}
