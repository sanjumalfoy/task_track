package sajeevan.task_track.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import sajeevan.task_track.Entity.TaskUpdates;

@Repository
public interface TaskUpdatesRepository extends JpaRepository<TaskUpdates , Long> {

    // Fetches the conversation thread in order of newest notes first
    List<TaskUpdates> findByTaskIdOrderByCreatedAtDesc(Long id);

}
