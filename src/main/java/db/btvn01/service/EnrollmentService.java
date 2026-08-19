package db.btvn01.service;

import db.btvn01.model.Enrollment;
import db.btvn01.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public Enrollment saveEnrollment(Enrollment instructor) {
        return enrollmentRepository.save(instructor);
    }

    public Enrollment updateEnrollment(Long id, Enrollment instructor) {
        return enrollmentRepository.update(id, instructor);
    }

    public Enrollment deleteEnrollment(Long id) {
        return enrollmentRepository.delete(id);
    }
}
