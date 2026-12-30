package student_management;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByDepartment(String department);

    List<Student> findByStudentName(String studentName);

    List<Student> findByMarksGreaterThan(double marks);

    @Query("SELECT s FROM Student s WHERE s.marks > :marks")
    List<Student> findStudentsWithMarksAbove(@Param("marks") double marks);

    @Query("SELECT s FROM Student s WHERE s.department = :department")
    List<Student> findStudentsByDepartmentJPQL(@Param("department") String department);
}