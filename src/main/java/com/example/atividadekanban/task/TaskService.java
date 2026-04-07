package com.example.atividadekanban.task;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.atividadekanban.column.KanbanColumn;
import com.example.atividadekanban.column.KanbanColumnRepository;
import com.example.atividadekanban.task.dto.CreateTaskDTO;
import com.example.atividadekanban.task.dto.ResponseTaskDTO;
import com.example.atividadekanban.task.dto.UpdateTaskDTO;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private KanbanColumnRepository columnRepository;

    //cria a task
    public ResponseTaskDTO createTask(CreateTaskDTO dto) {
        // 1. Validar se a coluna pai existe
        KanbanColumn column = columnRepository.findById(dto.getColumnId())
                .orElseThrow(() -> new IllegalArgumentException("Coluna não encontrada com o ID: " + dto.getColumnId()));

        // 2. Criar a Entity e mapear campos simples
        Task task = new Task();
        task.setName(dto.getName());
        task.setPosition(dto.getPosition());
        task.setCompleted(dto.isCompleted());
        task.setTags(dto.getTags());
        task.setKanbanColumn(column); // Associando o objeto KanbanColumn

        // 3. Conversão de String (ISO) para java.util.Date
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        try {
            task.setCreatedAtDate(formatter.parse(dto.getCreatedDate()));
            task.setDueDate(formatter.parse(dto.getDueDate()));
        } catch (Exception e) {
            throw new IllegalArgumentException("Formato de data inválido. Use: YYYY-MM-DDTHH:mm:ss");
        }

        // 4. Salvar no banco
        Task savedTask = taskRepository.save(task);

        // 5. Retornar DTO de Resposta
        return new ResponseTaskDTO(
                savedTask.getId(), 
                savedTask.getName(), 
                savedTask.getPosition(), 
                savedTask.getCreatedAtDate().toString(), 
                savedTask.getDueDate().toString(), 
                savedTask.isCompleted(), 
                savedTask.getTags(), 
                savedTask.getKanbanColumn().getId(), 
                savedTask.getKanbanColumn() 
        );
    }

    //lista
    public List<ResponseTaskDTO> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();

        // Formatador data
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");

        return tasks.stream()
                .map(task -> new ResponseTaskDTO(
                task.getId(),
                task.getName(),
                task.getPosition(),
                task.getCreatedAtDate() != null ? formatter.format(task.getCreatedAtDate()) : null,
                task.getDueDate() != null ? formatter.format(task.getDueDate()) : null,
                task.isCompleted(),
                task.getTags(),
                task.getKanbanColumn() != null ? task.getKanbanColumn().getId() : null,
                task.getKanbanColumn()
        ))
                .collect(Collectors.toList()); // Finaliza a Stream transformando em lista
    }

    // add validação !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    //update
    public ResponseTaskDTO updateTask(String id, UpdateTaskDTO dto) {
        // 1. Busca a Task existente
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada: " + id));

        // 2. Atualiza os campos do DTO
        task.setName(dto.getName());
        task.setPosition(dto.getPosition());
        task.setCompleted(dto.isCompleted());
        task.setTags(dto.getTags());

        // 3. Conversão de Data (ajuste conforme seu padrão)
        if (dto.getDueDate() != null) {
            try {
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
                task.setDueDate(formatter.parse(dto.getDueDate()));
            } catch (Exception e) {
                throw new IllegalArgumentException("Data inválida. Use yyyy-MM-dd'T'HH:mm:ss");
            }
        }

        // 4. Salva (Mantém a mesma coluna/board)
        Task savedTask = taskRepository.save(task);

        // 5. Retorna o DTO com o objeto Column completo (8 parâmetros conforme seu DTO)
        return new ResponseTaskDTO(
                savedTask.getId(),
                savedTask.getName(),
                savedTask.getPosition(),
                savedTask.getCreatedAtDate().toString(),
                savedTask.getDueDate().toString(),
                savedTask.isCompleted(),
                savedTask.getTags(),
                savedTask.getKanbanColumn().getId(), // columnId
                savedTask.getKanbanColumn() // objeto column
        );
    }

    //deletar
    public void deleteTask(String id) {
        if (!taskRepository.existsById(id)) {
            throw new IllegalArgumentException("Task Nao encontrada  :" + id);
        }
        taskRepository.deleteById(id);
    }

}
