
package student_management;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;
    private final AddressRepository addressRepository;
    private final CourseRepository courseRepository;

    public StudentController(StudentRepository studentRepository,
                             AddressRepository addressRepository,
                             CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.addressRepository = addressRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with ID: " + id));
    }

    @PostMapping
    public Student addStudent(@Valid @RequestBody Student student) {

        if (studentRepository.existsById(student.getStudentId())) {
            throw new DuplicateStudentException("Student ID already exists");
        }

        return studentRepository.save(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @Valid @RequestBody Student student) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with ID: " + id));

        student.setStudentId(id);
        student.setAddress(existingStudent.getAddress());
        student.setDepartmentEntity(existingStudent.getDepartmentEntity());
        student.setCourses(existingStudent.getCourses());

        return studentRepository.save(student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with ID: " + id));

        studentRepository.delete(student);
        return "Student deleted successfully";
    }

    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(@PathVariable String department) {
        return studentRepository.findByDepartment(department);
    }

    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) {
        return studentRepository.findByStudentName(name);
    }

    @GetMapping("/marks/{marks}")
    public List<Student> getByMarks(@PathVariable double marks) {
        return studentRepository.findByMarksGreaterThan(marks);
    }

    @GetMapping("/page")
    public org.springframework.data.domain.Page<Student> getStudentsByPage(
            @RequestParam int page,
            @RequestParam int size) {
        return studentRepository.findAll(
            org.springframework.data.domain.PageRequest.of(page, size)
        );
    }

    @GetMapping("/sort")
    public List<Student> sortStudents(@RequestParam String field) {
        return studentRepository.findAll(
            org.springframework.data.domain.Sort.by(field)
        );
    }

    @PostMapping("/{id}/address")
    public Student addAddress(@PathVariable int id,
                              @RequestBody Address address) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with ID: " + id));

        student.setAddress(addressRepository.save(address));
        return studentRepository.save(student);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public Student assignCourse(@PathVariable int studentId,
                                @PathVariable int courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with ID: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                    new RuntimeException("Course not found with ID: " + courseId));

        List<Course> courses = student.getCourses();

        if (courses == null) {
            courses = new java.util.ArrayList<>();
        }

        courses.add(course);
        student.setCourses(courses);

        return studentRepository.save(student);
    }

    @GetMapping("/jpql/marks/{marks}")
    public List<Student> getStudentsWithMarksAbove(@PathVariable double marks) {
        return studentRepository.findStudentsWithMarksAbove(marks);
    }

    @GetMapping("/jpql/department/{department}")
    public List<Student> getStudentsByDepartmentJPQL(
            @PathVariable String department) {
        return studentRepository.findStudentsByDepartmentJPQL(department);
    }
}
