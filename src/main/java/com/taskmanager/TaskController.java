package com.taskmanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000") // For React frontend
public class TaskController {

  @Autowired
  private TaskRepository taskRepository;

  // GET all tasks
  @GetMapping
  public List<Task> getAllTasks() {
    return taskRepository.findAll();
  }

  // GET task by ID
  @GetMapping("/{id}")
  public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
    Optional<Task> task = taskRepository.findById(id);
    return task.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  // POST create new task
  @PostMapping
  public Task createTask(@RequestBody Task task) {
    return taskRepository.save(task);
  }

  // PUT update task
  @PutMapping("/{id}")
  public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
    Optional<Task> optionalTask = taskRepository.findById(id);
    if (optionalTask.isPresent()) {
      Task task = optionalTask.get();
      task.setTitle(taskDetails.getTitle());
      task.setDescription(taskDetails.getDescription());
      task.setDueDate(taskDetails.getDueDate());
      task.setCompleted(taskDetails.isCompleted());
      return ResponseEntity.ok(taskRepository.save(task));
    }
    return ResponseEntity.notFound().build();
  }

  // DELETE task
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
    if (taskRepository.existsById(id)) {
      taskRepository.deleteById(id);
      return ResponseEntity.ok().build();
    }
    return ResponseEntity.notFound().build();
  }

  // GET tasks by completion status
  @GetMapping("/status/{completed}")
  public List<Task> getTasksByStatus(@PathVariable boolean completed) {
    return taskRepository.findByCompleted(completed);
  }
}
