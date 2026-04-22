package com.todo.repos;

import com.todo.model.TodoItem;
import io.micronaut.data.annotation.Query;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;

import java.util.List;

@Repository
@JdbcRepository(dialect = Dialect.POSTGRES)
public interface TodoRepository extends CrudRepository<TodoItem, Long> {

    // Find by completed status
    List<TodoItem> findByCompleted(boolean completed);

    // Search by title (case-insensitive)
    List<TodoItem> findByTitleContainsIgnoreCase(String keyword);

    // Find incomplete tasks
    @Query("SELECT * FROM todo_item WHERE completed = false ORDER BY id DESC")
    List<TodoItem> findIncompleteTasks();

    // Count completed tasks
    long countByCompleted(boolean completed);

}
