package com.portfolio.taskmanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.taskmanager.dto.TaskRequestDTO;
import com.portfolio.taskmanager.dto.TaskResponseDTO;
import com.portfolio.taskmanager.model.Priority;
import com.portfolio.taskmanager.model.Status;
import com.portfolio.taskmanager.service.TaskService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TaskService taskService;

    @Test
    @DisplayName("POST /api/v1/tasks - Deve criar tarefa e retornar 201 Created")
    void createTask_ShouldReturn201() throws Exception {
        TaskRequestDTO requestDTO = TaskRequestDTO.builder()
                .title("Aprender Spring Boot")
                .description("Testando controller com MockMvc")
                .status(Status.PENDING)
                .priority(Priority.HIGH)
                .build();

        TaskResponseDTO responseDTO = TaskResponseDTO.builder()
                .id(1L)
                .title("Aprender Spring Boot")
                .description("Testando controller com MockMvc")
                .status(Status.PENDING)
                .priority(Priority.HIGH)
                .createdAt(LocalDateTime.now())
                .build();

        when(taskService.createTask(any(TaskRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Aprender Spring Boot"))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    @DisplayName("POST /api/v1/tasks - Deve retornar 400 Bad Request se título for em branco")
    void createTask_InvalidTitle_ShouldReturn400() throws Exception {
        TaskRequestDTO invalidDTO = TaskRequestDTO.builder()
                .title("")
                .status(Status.PENDING)
                .priority(Priority.LOW)
                .build();

        mockMvc.perform(post("/api/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors.title").exists());
    }

    @Test
    @DisplayName("GET /api/v1/tasks - Deve listar tarefas e retornar 200 OK")
    void getAllTasks_ShouldReturn200() throws Exception {
        TaskResponseDTO responseDTO = TaskResponseDTO.builder()
                .id(1L)
                .title("Tarefa 1")
                .status(Status.PENDING)
                .priority(Priority.MEDIUM)
                .build();

        when(taskService.getAllTasks(null, null)).thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/v1/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Tarefa 1"));
    }
}
