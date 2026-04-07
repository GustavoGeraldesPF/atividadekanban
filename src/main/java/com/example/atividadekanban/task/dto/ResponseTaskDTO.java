package com.example.atividadekanban.task.dto;

import com.example.atividadekanban.column.KanbanColumn;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseTaskDTO {

    private String id;
    private String name;
    private Integer position;
    private String createdDate;
    private String dueDate;
    private boolean completed;
    private java.util.List<String> tags;
    private String columnId;
    private KanbanColumn column;
}
