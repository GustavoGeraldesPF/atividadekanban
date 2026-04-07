package com.example.atividadekanban.column;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.atividadekanban.board.Board;
import com.example.atividadekanban.board.BoardRepository;
import com.example.atividadekanban.column.dto.CreateKanbanColumnDTO;
import com.example.atividadekanban.column.dto.ResposeKanbanColumDTO;
import com.example.atividadekanban.column.dto.UpdateKanbanColumnDTO;

@Service
public class KanbanColumnService {

    //repositorio column
    @Autowired
    private KanbanColumnRepository kanbanColumnRepository;

    //repositorio board
    @Autowired
    private BoardRepository boardRepository;

    //criar KanbanColumn
    public ResposeKanbanColumDTO createKanbanColum(CreateKanbanColumnDTO dto) {
        // verifica se o nome ja existe
        if (kanbanColumnRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Column com o nome '" + dto.getName() + "' já existe.");
        }

        // Buscar o Board no banco de dados usando o ID do DTO
        Board board = boardRepository.findById(dto.getBoardId())
                .orElseThrow(() -> new IllegalArgumentException("Board não encontrado com o ID: " + dto.getBoardId()));

        //Mapear DTO para Entity e o valida
        KanbanColumn column = new KanbanColumn();

        if ("".equals(dto.getName())) {
            throw new IllegalArgumentException("nome nulo");
        }
        column.setName(dto.getName());

        if ("".equals(dto.getPosition())) {
            throw new IllegalArgumentException("Position nulo");
        }
        column.setPosition(dto.getPosition());

        //validacao do board feita ao buscalo por id
        column.setBoard(board);

        //Salvar no Banco de Dados
        KanbanColumn savedColumn = kanbanColumnRepository.save(column);

        // Retornar o DTO de Resposta
        return new ResposeKanbanColumDTO(
                savedColumn.getId(),
                savedColumn.getName(),
                savedColumn.getPosition(),
                savedColumn.getBoard()
        );
    }

    //lista
    public List<ResposeKanbanColumDTO> getAllColumns() {
        List<KanbanColumn> Columns = kanbanColumnRepository.findAll();
        //passa por todos os columns e add eles em lista
        return Columns.stream()
                .map(Column -> new ResposeKanbanColumDTO(Column.getId(), Column.getName(), Column.getPosition(), Column.getBoard()))
                .toList();
    }

    //atualiza
    public ResposeKanbanColumDTO updateColumn(String id, UpdateKanbanColumnDTO dto) {
        //Busca a coluna por id
        KanbanColumn column = kanbanColumnRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Coluna não encontrada: " + id));

        // 2. Atualiza apenas os dados validos pelo DTO de Update
        // Buscar o Board no banco de dados usando o ID do DTO
        if (!"".equals(dto.getBoardId())) {
            Board board = boardRepository.findById(dto.getBoardId())
                    .orElseThrow(() -> new IllegalArgumentException("Board não encontrado com o ID: " + dto.getBoardId()));
            column.setBoard(board);
        }

        if (!"".equals(dto.getName())) {
            column.setName(dto.getName());
        }

        if (!"".equals(dto.getPosition())) {
            column.setPosition(dto.getPosition());
        }

        // 3. Salva a coluna. O board_id no banco permanecerá o mesmo.
        KanbanColumn savedColumn = kanbanColumnRepository.save(column);

        // 4. Retorna o DTO. 
        // Certifique-se que o construtor do ResposeKanbanColumDTO aceite (String, String, int, Board)
        return new ResposeKanbanColumDTO(
                savedColumn.getId(),
                savedColumn.getName(),
                savedColumn.getPosition(),
                savedColumn.getBoard()
        );
    }

    //deleta
    public void deleteKanbanColumn(String id) {
        if (!kanbanColumnRepository.existsById(id)) {
            throw new IllegalArgumentException("Column não encontrada  :" + id);
        }
        kanbanColumnRepository.deleteById(id);
    }

}
