package ua.repository;

import java.util.List;

import ua.model.Course;
import ua.model.CourseLevel;
import ua.util.Logger;

public class CourseRepository extends GenericRepository<Course> {
    
    public CourseRepository() {
        super("курси");
    }
    
    // Сортування за кредитами (лямбда)
    public List<Course> sortByCredits(String order) {
        Logger.info("Сортування курсів за кредитами: " + order);
        return sortBy((c1, c2) -> Integer.compare(c1.credits(), c2.credits()), order);
    }
    
    // Сортування за датою початку (method reference)
    public List<Course> sortByStartDate(String order) {
        Logger.info("Сортування курсів за датою початку: " + order);
        return sortBy(Course::compareByStartDate, order);
    }
    
    // Сортування за рівнем (method reference)
    public List<Course> sortByLevel(String order) {
        Logger.info("Сортування курсів за рівнем: " + order);
        return sortBy(Course::compareByLevel, order);
    }
    
    // Сортування за кредитами (спадання) - метод reference
    public List<Course> sortByCreditsDesc() {
        Logger.info("Сортування курсів за кредитами (спадання)");
        return sortBy(Course::compareByCreditsDesc, "desc");
    }
    
    // Пошук курсів за рівнем
    public List<Course> findByLevel(CourseLevel level) {
        Logger.info("Пошук курсів за рівнем: " + level);
        return find(course -> course.level() == level);
    }
    
    // Пошук курсів з кредитами більше ніж
    public List<Course> findByCreditsGreaterThan(int minCredits) {
        Logger.info("Пошук курсів з кредитами більше ніж: " + minCredits);
        return find(course -> course.credits() > minCredits);
    }
}