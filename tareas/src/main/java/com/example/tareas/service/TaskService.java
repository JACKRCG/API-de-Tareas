package com.example.tareas.service;

import com.example.tareas.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskService {

    List<Task> getTasks();
    Optional<Task> getTask(Long id);
    void completeTask(Long id);
    void saveOrUpdate(Task task);
    void delete(Long id);

}
