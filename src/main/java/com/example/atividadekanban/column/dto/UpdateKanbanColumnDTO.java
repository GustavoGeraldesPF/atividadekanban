package com.example.atividadekanban.column.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateKanbanColumnDTO {

    private String id;
    private String name;
    private Integer position;
    private String boardId;
}
