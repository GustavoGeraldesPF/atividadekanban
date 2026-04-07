package com.example.atividadekanban.board.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//responsavel por criar e atualizar o board
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateBoardDTO {

    @NotBlank(message = "Board name must not be blank")
    private String name;

}
