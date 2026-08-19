package db.btvn01.repository;

import db.btvn01.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    public final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Dua Anh", "ducanh@gmail.com"));
        instructors.add(new Instructor(2L, "Phan Anh", "phananh@gmail.com"));
        instructors.add(new Instructor(3L, "Anh Tai", "anhtai@gmail.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }
}
