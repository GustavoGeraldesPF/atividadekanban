package com.example.atividadekanban.column.dto;

import com.example.atividadekanban.board.Board;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResposeKanbanColumDTO {
    private String id;
    private String name;
    private Integer position;
    private Board board;
}