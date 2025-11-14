package com.example.crud.crud.service;

import com.example.crud.crud.model.Course;
import com.example.crud.crud.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public List<Course> getAll() {
        return repo.findAll();
    }

    public Course getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Course create(Course course) {
        return repo.save(course);
    }

    public Course update(Integer id, Course course) {
        Course existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setCname(course.getCname());  // Changed from setCName to setCname
        existing.setFaculty(course.getFaculty());
        existing.setCredit(course.getCredit());
        existing.setType(course.getType());
        existing.setSlot(course.getSlot());
        existing.setNoEnrolled(course.getNoEnrolled());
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
