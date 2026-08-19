package db.btvn01.repository;

import db.btvn01.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    public final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1L, "Thanh Long", 1L));
        enrollments.add(new Enrollment(2L, "Trung Duc", 1L));
        enrollments.add(new Enrollment(3L, "Duc Hieu", 2L));
        enrollments.add(new Enrollment(4L, "Dac Tai", 3L));
        enrollments.add(new Enrollment(5L, "Trung Kien", 1L));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }
}

