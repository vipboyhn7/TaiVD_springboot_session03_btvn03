package db.btvn01.repository;

import db.btvn01.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    public final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(1L, "Lap trinh java co ban", "ACTIVE", 1L));
        courses.add(new Course(2L, "Lap trinh python co ban", "ACTIVE", 1L));
        courses.add(new Course(3L, "Lap trinh java nang cao", "INACTIVE", 2L));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Course save(Course course) {
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course course) {
        Course oldCourse = findById(id);
        if (oldCourse == null) {
            return null;
        }

        oldCourse.setTitle(course.getTitle());
        oldCourse.setStatus(course.getStatus());
        oldCourse.setInstructorId(course.getInstructorId());

        return oldCourse;
    }

    public Course delete(Long id) {
        Course course = findById(id);
        if (course == null) {
            return null;
        }
        courses.remove(course);
        return course;
    }
}
