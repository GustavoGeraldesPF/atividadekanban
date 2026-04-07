package com.example.atividadekanban.board;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.atividadekanban.board.dto.CreateBoardDTO;
import com.example.atividadekanban.board.dto.ResponseBoardDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/boards")
public class BoardController {

    @Autowired
    private BoardService boardService;

    //adiciona o board
    @PostMapping
    public ResponseBoardDTO createBoard(@RequestBody @Valid CreateBoardDTO dto) {
        return boardService.createBoard(dto);
    }

    //retorna todos os boards
    @GetMapping
    public List<ResponseBoardDTO> getAllBoards() {
        return boardService.getAllBoards();
    }

    //procura o board por id
    @GetMapping("/{id}")
    public ResponseBoardDTO getBoardById(@PathVariable String id){
        return boardService.getBoardById(id);
    }

    //atualiza o board
    @PutMapping("/{id}")
    public ResponseBoardDTO updateBoardById(@PathVariable String id, @RequestBody @Valid CreateBoardDTO dto) {
        return boardService.updateBoard(id, dto);
    }

    //deleta o board
    @DeleteMapping("/{id}")
    public void deleteBoard(@PathVariable String id) {
        boardService.deleteBoard(id);
    }

}
