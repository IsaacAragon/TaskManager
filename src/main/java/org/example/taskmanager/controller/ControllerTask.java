package org.example.taskmanager.controller;



import org.example.taskmanager.model.Task;
import org.example.taskmanager.service.ServiceTask;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task")
public class ControllerTask {

    private final ServiceTask service;

    public ControllerTask(ServiceTask service) {
        this.service = service;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Task>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/task/{id}")
    public ResponseEntity<Task> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping("/save")
    public ResponseEntity<Task> save(@RequestBody Task task) {
        return ResponseEntity.ok(service.save(task));
    }
}
