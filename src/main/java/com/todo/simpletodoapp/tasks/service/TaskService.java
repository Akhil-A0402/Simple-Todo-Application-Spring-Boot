package com.todo.simpletodoapp.tasks.service;

import com.todo.simpletodoapp.tasks.models.Task;
import com.todo.simpletodoapp.tasks.repo.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);

        taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTask(Long id) {
        Task t = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Task ID"));

        t.setCompleted(!t.isCompleted());
        taskRepository.save(t);
    }
}
