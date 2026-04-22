package com.todo;

import com.todo.model.TodoItem;
import com.todo.service.TodoService;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Consumes;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.annotation.QueryValue;

import java.util.List;
import java.util.Optional;

@Controller("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @Post
    @Consumes(MediaType.APPLICATION_JSON)
    public TodoItem create(@Body TodoItem todoItem) {
        return todoService.createTodo(todoItem);
    }

    @Get
    @Produces(MediaType.APPLICATION_JSON)
    public List<TodoItem> getAll(@Nullable @QueryValue Boolean completed,
                                 @Nullable @QueryValue String title) {
        if (completed != null) {
            return todoService.findByCompleted(completed);
        }
        if (title != null) {
            return todoService.findByTitleContainsIgnoreCase(title);
        }

        return todoService.getAllTodos();
    }

    @Get("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Optional<TodoItem> getById(Long id) {
        return todoService.getTodoById(id);
    }

    @Put("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public TodoItem update(Long id, @Body TodoItem todoItem) {
        return todoService.updateTodo(id, todoItem);
    }

    @Delete("/{id}")
    public void delete(Long id) {
        todoService.deleteTodoById(id);
    }
}

