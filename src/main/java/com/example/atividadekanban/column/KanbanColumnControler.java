package com.example.atividadekanban.column;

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

import com.example.atividadekanban.column.dto.CreateKanbanColumnDTO;
import com.example.atividadekanban.column.dto.ResposeKanbanColumDTO;
import com.example.atividadekanban.column.dto.UpdateKanbanColumnDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/Columns")
public class KanbanColumnControler {

    @Autowired
    private KanbanColumnService kanbanColumnService;

    //cria Column
    @PostMapping
    public ResposeKanbanColumDTO createColumn(@RequestBody @Valid CreateKanbanColumnDTO dto){
        return kanbanColumnService.createKanbanColum(dto);
    }

    //recupera todas as columns
    @GetMapping
    public List<ResposeKanbanColumDTO> getAllColumns(){
        return kanbanColumnService.getAllColumns();
    }

    //recupera por id
    @GetMapping("/{id}")
    public ResposeKanbanColumDTO getById(@PathVariable String id){
        kanbanColumnService.getKanbanColum(id);
    }

    //deleta column com id
    @DeleteMapping("/{id}")
    public void deleteColum(@PathVariable String id){
        kanbanColumnService.deleteKanbanColumn(id);
    }

    //atualiza column com id
    @PutMapping("/{id}")
    public void updateColumn(@PathVariable String id,@RequestBody @Valid UpdateKanbanColumnDTO dto){
        kanbanColumnService.updateColumn(id, dto);
    }
}
