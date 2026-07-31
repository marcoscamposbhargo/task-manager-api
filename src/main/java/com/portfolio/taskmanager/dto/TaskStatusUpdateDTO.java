package com.portfolio.taskmanager.dto;

import com.portfolio.taskmanager.model.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Objeto para atualização parcial apenas do status da tarefa")
public class TaskStatusUpdateDTO {

    @NotNull(message = "O novo status é obrigatório")
    @Schema(description = "Novo status da tarefa", example = "COMPLETED")
    private Status status;
}
