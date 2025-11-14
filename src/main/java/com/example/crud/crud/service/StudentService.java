package com.example.crud.crud.service;

import com.example.crud.crud.model.Student;
import com.example.crud.crud.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Student create(Student student) {
        return repo.save(student);
    }

    public Student update(Integer id, Student student) {
        Student existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setSname(student.getSname());
        existing.setDept(student.getDept());
        existing.setYear(student.getYear());
        existing.setCourseA(student.getCourseA());
        existing.setCourseB(student.getCourseB());
        existing.setCourseC(student.getCourseC());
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
