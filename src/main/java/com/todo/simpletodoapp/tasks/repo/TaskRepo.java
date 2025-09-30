package com.todo.simpletodoapp.tasks.repo;

import com.todo.simpletodoapp.tasks.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepo extends JpaRepository<Task, Long> {
}
