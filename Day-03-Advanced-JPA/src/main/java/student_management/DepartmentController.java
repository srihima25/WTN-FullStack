package student_management;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;

    public DepartmentController(DepartmentRepository departmentRepository,
                                StudentRepository studentRepository) {
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @PostMapping
    public Department addDepartment(@RequestBody Department department) {
        return departmentRepository.save(department);
    }

    @PostMapping("/{departmentId}/students/{studentId}")
    public Student assignStudent(@PathVariable int departmentId,
                                 @PathVariable int studentId) {

        Department department = departmentRepository.findById(departmentId).orElse(null);
        Student student = studentRepository.findById(studentId).orElse(null);

        if (department != null && student != null) {
            student.setDepartmentEntity(department);
            return studentRepository.save(student);
        }

        return null;
    }
}