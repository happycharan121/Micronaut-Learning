package com.todo.service;

import com.todo.model.TodoItem;
import com.todo.repos.TodoRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.Optional;

@Singleton
public class TodoService {

    private final TodoRepository todoRepository;

    @Inject
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public TodoItem createTodo(TodoItem todoItem) {
        return todoRepository.save(todoItem);
    }

    public List<TodoItem> getAllTodos() {
        return (List<TodoItem>) todoRepository.findAll();
    }

    public Optional<TodoItem> getTodoById(Long id) {
        return todoRepository.findById(id);
    }

    public TodoItem updateTodo(Long id, TodoItem todoItem) {
        if (todoRepository.existsById(id)) {
            todoItem.setId(id);
            return todoRepository.update(todoItem);
        }
        return null;
    }

    public void deleteTodoById(Long id) {
        todoRepository.deleteById(id);
    }

    public List<TodoItem> findByCompleted(boolean completed) {
        return todoRepository.findByCompleted(completed);
    }

    public List<TodoItem> findByTitleContainsIgnoreCase(String keyword) {
        return todoRepository.findByTitleContainsIgnoreCase(keyword);
    }

}


