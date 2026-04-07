package com.example.atividadekanban.board;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.atividadekanban.board.dto.CreateBoardDTO;
import com.example.atividadekanban.board.dto.ResponseBoardDTO;

@Service
public class BoardService {

    //repositorio board
    @Autowired
    private BoardRepository boardRepository;


    //board é o unico com update validado por meio de DTO devido ao reaproveitamento da clase CreateBoardDTO

    //criar board------------------------------------------------------------------------------------------------------------
    public ResponseBoardDTO createBoard(CreateBoardDTO dto) {

        //verifica se o board ja existe
        if (boardRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Board com o nome '" + dto.getName() + "' já existe.");
        }

        //cria um obj board com nome informado
        Board board = new Board();

        //add informacao com validacao(validacao feita no DTO)
        board.setName(dto.getName());

        //salva o board no banco
        Board savedBoard = boardRepository.save(board);
        return new ResponseBoardDTO(savedBoard.getId(), savedBoard.getName());
    }

    //lista todos os boards------------------------------------------------------------------------------------------------------------
    public List<ResponseBoardDTO> getAllBoards() {
        List<Board> boards = boardRepository.findAll();

        //passa por todos os boards e os coloca em uma lista
        return boards.stream()
                .map(board -> new ResponseBoardDTO(board.getId(), board.getName()))
                .toList();
    }

    //recupra board especifico pelo seu id------------------------------------------------------------------------------------------------------------
    public ResponseBoardDTO getBoardById(String id) {
        //passa por todos os boards até encontrar o id informado,caso nao o encontre retorna ilegal argument exeption
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Board não encontrado: " + id));
        return new ResponseBoardDTO(board.getId(), board.getName());
    }

    //atualizar board------------------------------------------------------------------------------------------------------------
    public ResponseBoardDTO updateBoard(String id, CreateBoardDTO dto) {

        //verifica se o board ja existe
        if (boardRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Board com o nome '" + dto.getName() + "' já existe.");
        }

        //passa por todos os boards até encontrar o id informado,caso nao o encontre retorna ilegal argument exeption
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Board não encontrado: " + id));

        //troca informacao do board(validado pelo DTO)
        board.setName(dto.getName());
        Board updatedBoard = boardRepository.save(board);
        return new ResponseBoardDTO(updatedBoard.getId(), updatedBoard.getName());
    }

    //deletar board------------------------------------------------------------------------------------------------------------
    public void deleteBoard(String id) {
        //passa por todos os boards até encontrar o id informado,caso nao o encontre retorna ilegal argument exeption
        if (!boardRepository.existsById(id)) {
            throw new IllegalArgumentException("Board não encontrado: " + id);
        }
        //deleta o board do banco
        boardRepository.deleteById(id);
    }
}
