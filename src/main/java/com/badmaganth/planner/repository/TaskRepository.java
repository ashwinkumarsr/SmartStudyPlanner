package com.badmaganth.planner.repository;

import com.badmaganth.planner.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByOrderByDueDateAsc();
    long countByCompleted(boolean completed);
}
