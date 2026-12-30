package student_management;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllStudents() {
        when(studentRepository.findAll()).thenReturn(Arrays.asList(
                new Student(101, "Himi", "CSE", "himi@gmail.com", 92),
                new Student(102, "Ravi", "ECE", "ravi@gmail.com", 85)
        ));

        assertEquals(2, studentService.getAllStudents().size());
    }

    @Test
    void testGetStudentById() {
        Student student = new Student(
                101, "Himi", "CSE", "himi@gmail.com", 92);

        when(studentRepository.findById(101))
                .thenReturn(Optional.of(student));

        assertEquals("Himi", studentService.getStudentById(101).getStudentName());
    }

    @Test
    void testAddStudent() {
        Student student = new Student(
                103, "Priya", "CSE", "priya@gmail.com", 88);

        when(studentRepository.existsById(103)).thenReturn(false);
        when(studentRepository.save(student)).thenReturn(student);

        Student result = studentService.addStudent(student);

        assertEquals("Priya", result.getStudentName());
        verify(studentRepository).save(student);
    }

    @Test
    void testDeleteStudent() {
        Student student = new Student(
                101, "Himi", "CSE", "himi@gmail.com", 92);

        when(studentRepository.findById(101))
                .thenReturn(Optional.of(student));

        studentService.deleteStudent(101);

        verify(studentRepository).delete(student);
    }
}