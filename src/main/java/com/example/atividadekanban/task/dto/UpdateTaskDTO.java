package com.example.atividadekanban.task.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTaskDTO {
    private String name;
    private Integer position;
    private String dueDate;
    private boolean completed;
    private java.util.List<String> tags;
}