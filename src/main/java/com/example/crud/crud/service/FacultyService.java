package com.example.crud.crud.service;

import com.example.crud.crud.model.Faculty;
import com.example.crud.crud.repository.FacultyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacultyService {

    private final FacultyRepository repo;

    public FacultyService(FacultyRepository repo) {
        this.repo = repo;
    }

    public List<Faculty> getAll() {
        return repo.findAll();
    }

    public Faculty getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Faculty create(Faculty faculty) {
        return repo.save(faculty);
    }

    public Faculty update(Integer id, Faculty faculty) {
        Faculty existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setFname(faculty.getFname());  // Changed from setFName to setFname
        existing.setCourse(faculty.getCourse());
        existing.setDept(faculty.getDept());
        existing.setClassRoom(faculty.getClassRoom());
        return repo.save(existing);
    }

    public boolean delete(Integer id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
