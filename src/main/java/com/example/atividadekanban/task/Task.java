package com.example.atividadekanban.task;

import java.util.Date;
import java.util.List;

import com.example.atividadekanban.column.KanbanColumn;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "task")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID)
    private String id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private int position;

    @Column(nullable = false)
    @jakarta.persistence.Temporal(jakarta.persistence.TemporalType.TIMESTAMP) // Garante data + hora
    private Date createdAtDate;

    @Column(nullable = false)
    @jakarta.persistence.Temporal(jakarta.persistence.TemporalType.TIMESTAMP) // Garante data + hora
    private Date dueDate;

    @Column(nullable = false)
    private boolean completed;

    @ElementCollection
    @CollectionTable(name = "task_tags", joinColumns = @JoinColumn(name = "task_id"))
    @jakarta.persistence.Column(name = "tags")
    private List<String> tags;

    @ManyToOne
    @JoinColumn(name = "column_id", referencedColumnName = "id")
    private KanbanColumn kanbanColumn;
}