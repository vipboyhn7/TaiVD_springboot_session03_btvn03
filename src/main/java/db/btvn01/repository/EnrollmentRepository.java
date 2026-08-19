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

    public Enrollment findById(Long id) {
        return enrollments
                .stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Enrollment save(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(Long id, Enrollment enrollment) {
        Enrollment oldEnrollment = findById(id);
        if (oldEnrollment == null) {
            return save(enrollment);
        }

        oldEnrollment.setStudentName(enrollment.getStudentName());
        return oldEnrollment;
    }

    public Enrollment delete(Long id) {
        Enrollment oldEnrollment = findById(id);
        if (oldEnrollment == null) {
            return null;
        }
        enrollments.remove(oldEnrollment);
        return oldEnrollment;
    }
}

