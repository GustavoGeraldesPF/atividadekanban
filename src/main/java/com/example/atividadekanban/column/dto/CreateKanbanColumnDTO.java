package com.example.atividadekanban.column.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateKanbanColumnDTO {

    @NotBlank(message = "Column name must not be blank")
    private String name;
    
    @NotNull
    private Integer position;

    @NotBlank(message = "Board ID must not be blank")
    private String boardId;

}
