package ua.repository;

import java.util.List;

import ua.model.Student;
import ua.util.Logger;

public class StudentRepository extends GenericRepository<Student> {
    
    public StudentRepository() {
        super("студенти");
    }
    
    // Сортування за датою зарахування (лямбда)
    public List<Student> sortByEnrollmentDate(String order) {
        Logger.info("Сортування студентів за датою зарахування: " + order);
        return sortBy((s1, s2) -> s1.enrollmentDate().compareTo(s2.enrollmentDate()), order);
    }
    
    // Сортування за email (method reference)
    public List<Student> sortByEmail(String order) {
        Logger.info("Сортування студентів за email: " + order);
        return sortBy(Student::compareByEmail, order);
    }
    
    // Сортування за тривалістю навчання (лямбда)
    public List<Student> sortByStudyDuration(String order) {
        Logger.info("Сортування студентів за тривалістю навчання: " + order);
        return sortBy((s1, s2) -> Integer.compare(s1.getStudyDurationMonths(), s2.getStudyDurationMonths()), order);
    }
    
    // Сортування за датою народження (method reference)
    public List<Student> sortByBirthDate(String order) {
        Logger.info("Сортування студентів за датою народження: " + order);
        return sortBy(Student::compareByBirthDate, order);
    }
    
    // Пошук активних студентів
    public List<Student> findActiveStudents() {
        Logger.info("Пошук активних студентів");
        return find(Student::isActiveStudent);
    }
    
    // Пошук за прізвищем
    public List<Student> findByLastName(String lastName) {
        Logger.info("Пошук студентів за прізвищем: " + lastName);
        return find(student -> student.lastName().equalsIgnoreCase(lastName));
    }
}