package com.example.atividadekanban.task;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, String> {

    @Override
    Optional<Task> findById(String id);

    Optional<Task> findByName(String name);

    Optional<Task> findByPosition(int position);

    List<Task> findByNameContainingIgnoreCase(String name);

    List<Task> findByKanbanColumnId(String columnId);

    List<Task> findByTagsContainingIgnoreCase(String tag);

    List<Task> findByCompleted(boolean completed);

    List<Task> findByDueDate(Date dueDate);

    List<Task> findByCreatedAtDate(Date createdADate);

    boolean existsByName(String name);

    
    
}
