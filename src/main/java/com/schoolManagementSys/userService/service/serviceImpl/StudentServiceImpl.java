package com.schoolManagementSys.userService.service.serviceImpl;

import com.schoolManagementSys.userService.dto.StudentRequest;
import com.schoolManagementSys.userService.dto.StudentResponse;
import com.schoolManagementSys.userService.model.Guardian;
import com.schoolManagementSys.userService.model.Person;
import com.schoolManagementSys.userService.model.Student;
import com.schoolManagementSys.userService.model.StudentStatus;
import com.schoolManagementSys.userService.repository.GuardianRepository;
import com.schoolManagementSys.userService.repository.PersonRepository;
import com.schoolManagementSys.userService.repository.StudentRepository;
import com.schoolManagementSys.userService.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private GuardianRepository guardianRepository;

    @Override
    public StudentResponse createStudent(StudentRequest request) {

        // 1. Validate person exists
        personRepository.findById(request.getPersonId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Person not found with id: " + request.getPersonId())
                );

        // 2. Enforce uniqueness
        studentRepository.findByPersonId(request.getPersonId())
                .ifPresent(s -> {
                    throw new IllegalStateException("Student already exists for this person");
                });

        studentRepository.findByEnrollmentId(request.getEnrollmentId())
                .ifPresent(s -> {
                    throw new IllegalStateException("Enrollment already linked to another student");
                });

        // 3. Create entity
        Student student = Student.builder()
                .personId(request.getPersonId())
                .enrollmentId(request.getEnrollmentId())
                .admissionDate(request.getAdmissionDate())
                .studentStatus(StudentStatus.ENROLLED)
                .build();

        // 4. Save
        Student saved = studentRepository.save(student);

        // 5. Map to response
        return mapToResponse(saved);
    }

//    generateStudentAge()

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return studentRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getByPersonId(Long personId) {
        return studentRepository.findByPersonId(personId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new IllegalArgumentException("Student not found for person"));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentByEnrollmentId(Long enrollmentId) {
        return studentRepository.findByEnrollmentId(enrollmentId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new IllegalArgumentException("Student not found for enrollment"));
    }

    @Override
    public List<StudentResponse> getStudentsForGuardian(Long guardianId) {

        Guardian guardian = guardianRepository.findById(guardianId)
                .orElseThrow(() -> new IllegalArgumentException("Guardian not found"));

        return guardian.getStudents()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentRequest request) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        if (request.getEnrollmentId() != null &&
                !request.getEnrollmentId().equals(student.getEnrollmentId())) {

            studentRepository.findByEnrollmentId(request.getEnrollmentId())
                    .ifPresent(s -> {
                        throw new IllegalStateException("Enrollment id already in use");
                    });

            student.setEnrollmentId(request.getEnrollmentId());
        }

        if (request.getAdmissionDate() != null) {
            student.setAdmissionDate(request.getAdmissionDate());
        }

        return mapToResponse(studentRepository.save(student));
    }

    @Override
    public void deactivateStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        student.setStudentStatus(StudentStatus.GRADUATED);
        studentRepository.save(student);
    }

    // -------- Mapper --------
    private StudentResponse mapToResponse(Student student) {
        return StudentResponse.builder()
                .id(student.getId())
                .personId(student.getPersonId())
                .enrollmentId(student.getEnrollmentId())
                .admissionDate(student.getAdmissionDate())
                .studentStatus(student.getStudentStatus())
                .build();
    }

//    addUpdateStudent Status where all the student Statuses Suspended, transfered, graduated, expelled.
}
