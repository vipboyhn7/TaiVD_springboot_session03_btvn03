package db.btvn01.service;

import db.btvn01.model.Course;
import db.btvn01.model.Instructor;
import db.btvn01.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course saveCourse(Course instructor) {
        return courseRepository.save(instructor);
    }

    public Course updateCourse(Long id, Course instructor) {
        return courseRepository.update(id, instructor);
    }

    public Course deleteCourse(Long id) {
        return courseRepository.delete(id);
    }

}
