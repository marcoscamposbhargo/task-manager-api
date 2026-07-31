package com.portfolio.taskmanager.dto;

import com.portfolio.taskmanager.model.Priority;
import com.portfolio.taskmanager.model.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Resposta de dados de uma tarefa")
public class TaskResponseDTO {

    @Schema(description = "Identificador único da tarefa", example = "1")
    private Long id;

    @Schema(description = "Título da tarefa", example = "Estudar Java 21 e Spring Boot")
    private String title;

    @Schema(description = "Descrição da tarefa", example = "Implementar testes de unidade e documentação Swagger")
    private String description;

    @Schema(description = "Categoria da tarefa", example = "Estudos")
    private String category;

    @Schema(description = "Status atual", example = "PENDING")
    private Status status;

    @Schema(description = "Nível de prioridade", example = "HIGH")
    private Priority priority;

    @Schema(description = "Data de criação")
    private LocalDateTime createdAt;

    @Schema(description = "Data da última atualização")
    private LocalDateTime updatedAt;

    @Schema(description = "Data limite de conclusão")
    private LocalDateTime dueDate;
}
