package com.example.atividadekanban.board.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//clase de resposta para o board
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseBoardDTO {

    private String id;
    private String name;

}
