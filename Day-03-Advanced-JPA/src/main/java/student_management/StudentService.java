package student_management;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with ID: " + id));
    }

    public Student addStudent(Student student) {
        if (studentRepository.existsById(student.getStudentId())) {
            throw new DuplicateStudentException("Student ID already exists");
        }
        return studentRepository.save(student);
    }

    public Student updateStudent(int id, Student student) {
        Student existingStudent = getStudentById(id);

        student.setStudentId(id);
        student.setAddress(existingStudent.getAddress());
        student.setDepartmentEntity(existingStudent.getDepartmentEntity());
        student.setCourses(existingStudent.getCourses());

        return studentRepository.save(student);
    }

    public void deleteStudent(int id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }
}