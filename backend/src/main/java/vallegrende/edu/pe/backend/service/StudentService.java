package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vallegrende.edu.pe.backend.model.Student;
import vallegrende.edu.pe.backend.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    @Transactional
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Transactional
    public Student updateStudent(Integer id, Student studentDetails) {
        return studentRepository.findById(id)
            .map(student -> {
                student.setFirstName(studentDetails.getFirstName());
                student.setLastName(studentDetails.getLastName());
                student.setBirthDate(studentDetails.getBirthDate());
                student.setStudentCode(studentDetails.getStudentCode());
                student.setBloodType(studentDetails.getBloodType());
                student.setEmergencyPhone(studentDetails.getEmergencyPhone());
                return studentRepository.save(student);
            })
            .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
    }

    @Transactional
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }
}
