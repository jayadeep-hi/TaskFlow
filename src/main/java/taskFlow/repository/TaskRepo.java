package taskFlow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import taskFlow.model.Task;

import java.util.List;

public interface TaskRepo extends JpaRepository<Task,Integer> {

    List<Task> findUserById(int userId);
}
