package com.example.crud.crud.controller;

import com.example.crud.crud.model.Faculty;
import com.example.crud.crud.service.FacultyService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/faculty")
@CrossOrigin(origins = "*")
public class FacultyController {

    private final FacultyService service;

    public FacultyController(FacultyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Faculty> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Faculty getOne(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Faculty create(@RequestBody Faculty faculty) {
        return service.create(faculty);
    }

    @PutMapping("/{id}")
    public Faculty update(@PathVariable Integer id, @RequestBody Faculty faculty) {
        return service.update(id, faculty);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id) ? "Deleted successfully" : "Not found";
    }
}
