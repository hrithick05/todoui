package com.app.rhkjk;

import com.app.rhkjk.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class TodoService {
    @Autowired
    private  TodoRepo todoRepo;

    public List<Todo> getAllTodos() {
        return todoRepo.findAll();
    }

    public Todo getTodoById(long id) {
        return todoRepo.findById(id).orElse(null);
    }

    public Todo createTodo(Todo todo) {
        return todoRepo.save(todo);
    }
    public Page<Todo> getTodosByPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return todoRepo.findAll(pageable);
    }

    public void deleteTodo(long id) {
        todoRepo.deleteById(id);
    }
    public Todo updateTodo(Todo todo) {
        return todoRepo.save(todo);
    }
    
}
