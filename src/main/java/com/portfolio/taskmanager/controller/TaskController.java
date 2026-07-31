package com.portfolio.taskmanager.controller;

import com.portfolio.taskmanager.dto.TaskRequestDTO;
import com.portfolio.taskmanager.dto.TaskResponseDTO;
import com.portfolio.taskmanager.dto.TaskStatusUpdateDTO;
import com.portfolio.taskmanager.model.Priority;
import com.portfolio.taskmanager.model.Status;
import com.portfolio.taskmanager.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "Endpoints para gerenciamento de tarefas")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Criar uma nova tarefa", description = "Cadastra uma nova tarefa na base de dados")
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO requestDTO) {
        TaskResponseDTO createdTask = taskService.createTask(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @GetMapping
    @Operation(summary = "Listar todas as tarefas", description = "Retorna todas as tarefas cadastradas com filtros opcionais por status e prioridade")
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(
            @Parameter(description = "Filtrar por status") @RequestParam(required = false) Status status,
            @Parameter(description = "Filtrar por prioridade") @RequestParam(required = false) Priority priority) {
        List<TaskResponseDTO> tasks = taskService.getAllTasks(status, priority);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tarefa por ID", description = "Retorna os detalhes de uma tarefa específica")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
        TaskResponseDTO task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar tarefa completa", description = "Atualiza todos os dados de uma tarefa existente pelo seu ID")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO requestDTO) {
        TaskResponseDTO updatedTask = taskService.updateTask(id, requestDTO);
        return ResponseEntity.ok(updatedTask);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualizar apenas o status da tarefa", description = "Atualiza o status (ex: PENDING -> COMPLETED) de uma tarefa específica")
    public ResponseEntity<TaskResponseDTO> updateTaskStatus(
            @PathVariable Long id,
            @Valid @RequestBody TaskStatusUpdateDTO statusDTO) {
        TaskResponseDTO updatedTask = taskService.updateTaskStatus(id, statusDTO);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir tarefa", description = "Remove uma tarefa da base de dados pelo seu ID")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
