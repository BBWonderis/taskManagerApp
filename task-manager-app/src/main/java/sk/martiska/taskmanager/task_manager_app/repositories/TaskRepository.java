package sk.martiska.taskmanager.task_manager_app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}
