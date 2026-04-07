package com.example.atividadekanban.task;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.atividadekanban.task.dto.ResponseTaskDTO;
import com.example.atividadekanban.task.dto.UpdateTaskDTO;

@RestController
@RequestMapping("/api/v1/Tasks")
public class TaskControler {

    @Autowired
    private TaskService taskService;

    @PutMapping("/{id}")
    public ResponseEntity<ResponseTaskDTO> updateTask(
            @PathVariable String id,
            @RequestBody UpdateTaskDTO dto // Use o DTO de Update aqui!
    ) {
        return ResponseEntity.ok(taskService.updateTask(id, dto));
    }

    @GetMapping
    public List<ResponseTaskDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {
        taskService.deleteTask(id);
    }
}
