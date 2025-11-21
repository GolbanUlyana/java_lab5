package ua.repository;

import java.util.List;

import ua.model.Teacher;
import ua.util.Logger;

public class TeacherRepository extends GenericRepository<Teacher> {
    
    public TeacherRepository() {
        super("викладачі");
    }
    
    // Сортування за досвідом (лямбда)
    public List<Teacher> sortByExperience(String order) {
        Logger.info("Сортування викладачів за досвідом: " + order);
        return sortBy((t1, t2) -> Integer.compare(t1.experienceYears(), t2.experienceYears()), order);
    }
    
    // Сортування за датою народження (method reference)
    public List<Teacher> sortByBirthDate(String order) {
        Logger.info("Сортування викладачів за датою народження: " + order);
        return sortBy(Teacher::compareByBirthDate, order);
    }
    
    // Сортування за досвідом (спадання) - метод reference
    public List<Teacher> sortByExperienceDesc() {
        Logger.info("Сортування викладачів за досвідом (спадання)");
        return sortBy(Teacher::compareByExperienceDesc, "desc");
    }
    
    // Пошук досвідчених викладачів
    public List<Teacher> findExperienced() {
        Logger.info("Пошук досвідчених викладачів");
        return find(Teacher::isExperienced);
    }
    
    // Пошук за ім'ям
    public List<Teacher> findByFirstName(String firstName) {
        Logger.info("Пошук викладачів за ім'ям: " + firstName);
        return find(teacher -> teacher.firstName().equalsIgnoreCase(firstName));
    }
}