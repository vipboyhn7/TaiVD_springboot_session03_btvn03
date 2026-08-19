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
}
