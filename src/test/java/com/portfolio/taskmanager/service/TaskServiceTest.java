package com.portfolio.taskmanager.service;

import com.portfolio.taskmanager.dto.TaskRequestDTO;
import com.portfolio.taskmanager.dto.TaskResponseDTO;
import com.portfolio.taskmanager.dto.TaskStatusUpdateDTO;
import com.portfolio.taskmanager.exception.ResourceNotFoundException;
import com.portfolio.taskmanager.model.Priority;
import com.portfolio.taskmanager.model.Status;
import com.portfolio.taskmanager.model.Task;
import com.portfolio.taskmanager.repository.TaskRepository;
import com.portfolio.taskmanager.service.impl.TaskServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    private Task sampleTask;
    private TaskRequestDTO sampleRequestDTO;

    @BeforeEach
    void setUp() {
        sampleTask = Task.builder()
                .id(1L)
                .title("Estudar Spring Boot")
                .description("Criar testes unitários")
                .status(Status.PENDING)
                .priority(Priority.HIGH)
                .createdAt(LocalDateTime.now())
                .build();

        sampleRequestDTO = TaskRequestDTO.builder()
                .title("Estudar Spring Boot")
                .description("Criar testes unitários")
                .status(Status.PENDING)
                .priority(Priority.HIGH)
                .build();
    }

    @Test
    @DisplayName("Deve criar uma tarefa com sucesso")
    void createTask_Success() {
        when(taskRepository.save(any(Task.class))).thenReturn(sampleTask);

        TaskResponseDTO response = taskService.createTask(sampleRequestDTO);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Estudar Spring Boot", response.getTitle());
        assertEquals(Status.PENDING, response.getStatus());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    @DisplayName("Deve buscar tarefa por ID existente com sucesso")
    void getTaskById_Success() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(sampleTask));

        TaskResponseDTO response = taskService.getTaskById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Estudar Spring Boot", response.getTitle());
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar tarefa por ID inexistente")
    void getTaskById_NotFound() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> taskService.getTaskById(99L));
    }

    @Test
    @DisplayName("Deve listar todas as tarefas")
    void getAllTasks_Success() {
        when(taskRepository.findAll()).thenReturn(List.of(sampleTask));

        List<TaskResponseDTO> tasks = taskService.getAllTasks(null, null);

        assertFalse(tasks.isEmpty());
        assertEquals(1, tasks.size());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve atualizar o status de uma tarefa com sucesso")
    void updateTaskStatus_Success() {
        TaskStatusUpdateDTO updateDTO = new TaskStatusUpdateDTO(Status.COMPLETED);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(sampleTask));
        when(taskRepository.save(any(Task.class))).thenReturn(sampleTask);

        TaskResponseDTO response = taskService.updateTaskStatus(1L, updateDTO);

        assertNotNull(response);
        verify(taskRepository, times(1)).save(sampleTask);
    }

    @Test
    @DisplayName("Deve deletar uma tarefa por ID")
    void deleteTask_Success() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(sampleTask));

        taskService.deleteTask(1L);

        verify(taskRepository, times(1)).delete(sampleTask);
    }
}
