package com.example.atividadekanban.column;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KanbanColumnRepository extends JpaRepository<KanbanColumn, String>{

    @Override
    Optional<KanbanColumn> findById(String id);

    Optional<KanbanColumn> findByName(String name);

    Optional<KanbanColumn> findByPosition(int position);

    List<KanbanColumn> findByNameContainingIgnoreCase(String name);

    Boolean existsByName(String name);
}
