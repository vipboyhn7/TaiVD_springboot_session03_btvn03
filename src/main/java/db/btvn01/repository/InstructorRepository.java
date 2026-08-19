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

    public Instructor findById(Long id) {
        return instructors.stream()
                .filter(in -> in.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Instructor save(Instructor instructor) {
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(Long id, Instructor instructor) {
        Instructor oldInstructor = findById(id);
        if (oldInstructor == null) {
            return null;
        }

        oldInstructor.setName(instructor.getName());
        oldInstructor.setEmail(instructor.getEmail());

        return oldInstructor;
    }

    public Instructor delete(Long id) {
        Instructor oldInstructor = findById(id);
        if (oldInstructor == null) {
            return null;
        }

        instructors.remove(oldInstructor);
        return oldInstructor;
    }
}
