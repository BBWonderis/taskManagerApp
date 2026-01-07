package sk.martiska.taskmanager.task_manager_app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.martiska.taskmanager.task_manager_app.domain.entities.Folder;

public interface FolderRepository extends JpaRepository<Folder, Long> {
}
