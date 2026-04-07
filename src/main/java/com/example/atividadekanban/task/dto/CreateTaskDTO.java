package com.example.atividadekanban.task.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTaskDTO {

    @NotBlank(message = "Task name must not be blank")
    private String name;

    @NotNull(message = "Position is required") 
    private Integer position;

    @NotBlank(message = "Created date must not be blank")
    private String createdDate;

    @NotBlank(message = "Due date must not be blank")
    private String dueDate;

    private boolean completed = false; 

    @NotNull(message = "Tags list is required")
    private List<String> tags;
    
    @NotBlank(message = "Column ID must not be blank")
    private String columnId;
}