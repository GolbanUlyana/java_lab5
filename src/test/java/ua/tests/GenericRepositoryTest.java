package ua.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import ua.model.Student;
import ua.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

class StudentRepositoryTest {

    private StudentRepository repository;
    private Student student1;
    private Student student2;
    private Student student3;

    @BeforeEach
    void setUp() throws Exception {
        repository = new StudentRepository();
        
        student1 = Student.createStudentWithValidation(
            "Марія", "Іванова", LocalDate.of(2000, 3, 20),
            "maria@example.com", LocalDate.of(2023, 9, 1));
        student2 = Student.createStudentWithValidation(
            "Петро", "Коваленко", LocalDate.of(1999, 12, 5),
            "petro@example.com", LocalDate.of(2023, 9, 1));
        student3 = Student.createStudentWithValidation(
            "Олександр", "Антонов", LocalDate.of(2001, 7, 15),
            "olexandr@example.com", LocalDate.of(2024, 1, 15));
        
        repository.addAll(List.of(student1, student2, student3));
    }

    @Test
    @DisplayName("Тестування сортування за email")
    void testSortByEmail() {
        List<Student> sorted = repository.sortByEmail("asc");
        
        assertEquals("maria@example.com", sorted.get(0).email());
        assertEquals("olexandr@example.com", sorted.get(1).email());
        assertEquals("petro@example.com", sorted.get(2).email());
    }

    @Test
    @DisplayName("Тестування сортування за датою зарахування")
    void testSortByEnrollmentDate() {
        List<Student> sorted = repository.sortByEnrollmentDate("desc");
        
        assertEquals(LocalDate.of(2024, 1, 15), sorted.get(0).enrollmentDate());
        assertEquals(LocalDate.of(2023, 9, 1), sorted.get(1).enrollmentDate());
        assertEquals(LocalDate.of(2023, 9, 1), sorted.get(2).enrollmentDate());
    }

    @Test
    @DisplayName("Тестування пошуку активних студентів")
    void testFindActiveStudents() {
        List<Student> active = repository.findActiveStudents();
        
        assertTrue(active.size() > 0);
        assertTrue(active.stream().allMatch(Student::isActiveStudent));
    }

    @Test
    @DisplayName("Тестування пошуку за прізвищем")
    void testFindByLastName() {
        List<Student> found = repository.findByLastName("Іванова");
        
        assertEquals(1, found.size());
        assertEquals("Іванова", found.get(0).lastName());
    }
}