
package student_management;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private Map<Integer, Student> students = new LinkedHashMap<>();

    // GET: Retrieve all students
    @GetMapping
    public Collection<Student> getAllStudents() {
        return students.values();
    }

    // GET: Retrieve student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return students.get(id);
    }

    // POST: Add a new student
    @PostMapping
    public String addStudent(@RequestBody Student student) {
        students.put(student.getStudentId(), student);
        return "Student added successfully!";
    }

    // PUT: Update student details
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                                @RequestBody Student student) {

        if (students.containsKey(id)) {
            student.setStudentId(id);
            students.put(id, student);
            return "Student updated successfully!";
        }

        return "Student not found!";
    }

    // DELETE: Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        if (students.containsKey(id)) {
            students.remove(id);
            return "Student deleted successfully!";
        }

        return "Student not found!";
    }
}
