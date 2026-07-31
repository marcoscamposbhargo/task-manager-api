package com.portfolio.taskmanager.service;

import com.portfolio.taskmanager.dto.TaskRequestDTO;
import com.portfolio.taskmanager.dto.TaskResponseDTO;
import com.portfolio.taskmanager.dto.TaskStatusUpdateDTO;
import com.portfolio.taskmanager.model.Priority;
import com.portfolio.taskmanager.model.Status;

import java.util.List;

public interface TaskService {

    TaskResponseDTO createTask(TaskRequestDTO requestDTO);

    List<TaskResponseDTO> getAllTasks(Status status, Priority priority);

    TaskResponseDTO getTaskById(Long id);

    TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO);

    TaskResponseDTO updateTaskStatus(Long id, TaskStatusUpdateDTO statusDTO);

    void deleteTask(Long id);
}
