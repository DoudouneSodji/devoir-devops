package edu.l3.devops;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    public record Todo(long id, String title, boolean done) {}

    private final List<Todo> todos = new CopyOnWriteArrayList<>();
    private final AtomicLong seq = new AtomicLong();

    @GetMapping
    public List<Todo> all() {
        return todos;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Todo create(@RequestBody Todo in) {
        Todo t = new Todo(seq.incrementAndGet(), in.title(), false);
        todos.add(t);
        return t;
    }
}
