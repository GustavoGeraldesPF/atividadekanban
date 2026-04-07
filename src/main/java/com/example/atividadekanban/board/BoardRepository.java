package com.example.atividadekanban.board;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository extends JpaRepository<Board, String> {

    @Override
    Optional<Board> findById(String id);

    Optional<Board> findByName(String name);

    List<Board> findByNameContainingIgnoreCase(String name);

    boolean existsByName(String name);

}
