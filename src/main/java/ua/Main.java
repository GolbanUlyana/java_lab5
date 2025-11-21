package ua;

import java.time.LocalDate;
import java.util.List;

import ua.exceptions.InvalidDataException;
import ua.model.Course;
import ua.model.CourseLevel;
import ua.model.Student;
import ua.model.Teacher;
import ua.repository.CourseRepository;
import ua.repository.StudentRepository;
import ua.repository.TeacherRepository;
import ua.util.FileDataReader;
import ua.util.Logger;

public class Main {
    public static void main(String[] args) {
        Logger.info("=== ПРОГРАМА ОНЛАЙН-КУРСІВ З РЕПОЗИТОРІЯМИ ЗАПУЩЕНА ===");
        
        try {
            // 1. Демонстрація читання даних з файлів
            System.out.println("\n1. ЧИТАННЯ ДАНИХ З ФАЙЛІВ:");
            List<Teacher> teachers = demonstrateFileReading();
            List<Student> students = demonstrateFileReadingStudents();
            List<Course> courses = demonstrateFileReadingCourses();
            
            // 2. Створення репозиторіїв та додавання даних
            System.out.println("\n2. РОБОТА З РЕПОЗИТОРІЯМИ:");
            demonstrateRepositories(teachers, students, courses);
            
            // 3. Демонстрація сортування
            System.out.println("\n3. ДЕМОНСТРАЦІЯ СОРТУВАННЯ:");
            demonstrateSorting();
            
            // 4. Демонстрація enum
            System.out.println("\n4. ДЕМОНСТРАЦІЯ ENUM:");
            demonstrateEnums();
            
            // 5. Демонстрація record
            System.out.println("\n5. ДЕМОНСТРАЦІЯ RECORD:");
            demonstrateRecords();
            
            // 6. Демонстрація switch expressions
            System.out.println("\n6. SWITCH EXPRESSIONS:");
            demonstrateSwitchExpressions();
            
            // 7. Демонстрація обробки винятків
            System.out.println("\n7. ОБРОБКА ВИНЯТКІВ:");
            demonstrateExceptionHandling();
            
            // 8. Демонстрація тестування
            System.out.println("\n8. ДЕМОНСТРАЦІЯ ТЕСТУВАННЯ:");
            demonstrateTesting();
            
            Logger.info("=== ПРОГРАМА УСПІШНО ЗАВЕРШЕНА ===");
            
        } catch (Exception e) {
            Logger.error("Критична помилка програми: " + e.getMessage());
            System.out.println("❌ Програма завершилася з помилкою: " + e.getMessage());
        }
    }
    
    private static List<Teacher> demonstrateFileReading() {
        Logger.info("Спроба читання викладачів з файлу");
        
        try {
            List<Teacher> teachers = FileDataReader.readTeachersFromFile("teachers.csv");
            System.out.println("✅ Успішно прочитано викладачів: " + teachers.size());
            return teachers;
            
        } catch (InvalidDataException e) {
            System.out.println("⚠️ Файл викладачів не знайдено. Використовуються тестові дані.");
            return createTestTeachers();
        }
    }
    
    private static List<Student> demonstrateFileReadingStudents() {
        Logger.info("Спроба читання студентів з файлу");
        
        try {
            List<Student> students = FileDataReader.readStudentsFromFile("students.csv");
            System.out.println("✅ Успішно прочитано студентів: " + students.size());
            return students;
            
        } catch (InvalidDataException e) {
            System.out.println("⚠️ Файл студентів не знайдено. Використовуються тестові дані.");
            return createTestStudents();
        }
    }
    
    private static List<Course> demonstrateFileReadingCourses() {
        Logger.info("Спроба читання курсів з файлу");
        
        try {
            List<Course> courses = FileDataReader.readCoursesFromFile("courses.csv");
            System.out.println("✅ Успішно прочитано курсів: " + courses.size());
            return courses;
            
        } catch (InvalidDataException e) {
            System.out.println("⚠️ Файл курсів не знайдено. Використовуються тестові дані.");
            return createTestCourses();
        }
    }
    
    private static void demonstrateRepositories(List<Teacher> teachers, List<Student> students, List<Course> courses) {
        // Створення репозиторіїв
        TeacherRepository teacherRepository = new TeacherRepository();
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        
        // Додавання даних до репозиторіїв
        teacherRepository.addAll(teachers);
        studentRepository.addAll(students);
        courseRepository.addAll(courses);
        
        System.out.println("✅ Створено репозиторії:");
        System.out.println("   - Викладачів: " + teacherRepository.size());
        System.out.println("   - Студентів: " + studentRepository.size());
        System.out.println("   - Курсів: " + courseRepository.size());
        
        // Демонстрація пошуку
        System.out.println("\n🔍 РЕЗУЛЬТАТИ ПОШУКУ:");
        
        // Пошук досвідчених викладачів
        List<Teacher> experiencedTeachers = teacherRepository.findExperienced();
        System.out.println("Досвідчені викладачі (" + experiencedTeachers.size() + "):");
        experiencedTeachers.forEach(t -> System.out.println("   - " + t.getFullName() + " (" + t.experienceYears() + " років)"));
        
        // Пошук активних студентів
        List<Student> activeStudents = studentRepository.findActiveStudents();
        System.out.println("\nАктивні студенти (" + activeStudents.size() + "):");
        activeStudents.forEach(s -> System.out.println("   - " + s.getFormattedName()));
        
        // Пошук курсів для початківців
        List<Course> beginnerCourses = courseRepository.findByLevel(CourseLevel.BEGINNER);
        System.out.println("\nКурси для початківців (" + beginnerCourses.size() + "):");
        beginnerCourses.forEach(c -> System.out.println("   - " + c.name()));
    }
    
    private static void demonstrateSorting() {
        System.out.println("\n📊 ДЕМОНСТРАЦІЯ СОРТУВАННЯ");
        
        // Створення тестових даних для демонстрації сортування
        TeacherRepository teacherRepo = createTeacherRepositoryWithTestData();
        StudentRepository studentRepo = createStudentRepositoryWithTestData();
        CourseRepository courseRepo = createCourseRepositoryWithTestData();
        
        // СОРТУВАННЯ ВИКЛАДАЧІВ
        System.out.println("\n🎓 СОРТУВАННЯ ВИКЛАДАЧІВ:");
        
        // Природне сортування (Comparable) - за прізвищем
        System.out.println("👉 За прізвищем (природний порядок):");
        teacherRepo.sortByIdentity("asc").forEach(t -> 
            System.out.println("   - " + t.getFullName() + " (" + t.experienceYears() + " років)"));
        
        // Сортування за досвідом (лямбда)
        System.out.println("\n👉 За досвідом (зростання):");
        teacherRepo.sortByExperience("asc").forEach(t -> 
            System.out.println("   - " + t.getFullName() + " (" + t.experienceYears() + " років)"));
        
        // Сортування за досвідом (спадання) - method reference
        System.out.println("\n👉 За досвідом (спадання):");
        teacherRepo.sortByExperienceDesc().forEach(t -> 
            System.out.println("   - " + t.getFullName() + " (" + t.experienceYears() + " років)"));
        
        // Сортування за датою народження (method reference)
        System.out.println("\n👉 За датою народження:");
        teacherRepo.sortByBirthDate("asc").forEach(t -> 
            System.out.println("   - " + t.getFullName() + " (" + t.birthDate() + ")"));
        
        // СОРТУВАННЯ СТУДЕНТІВ
        System.out.println("\n🎓 СОРТУВАННЯ СТУДЕНТІВ:");
        
        // Природне сортування (Comparable) - за прізвищем
        System.out.println("👉 За прізвищем (природний порядок):");
        studentRepo.sortByIdentity("asc").forEach(s -> 
            System.out.println("   - " + s.getFormattedName() + " (" + s.enrollmentDate() + ")"));
        
        // Сортування за email (method reference)
        System.out.println("\n👉 За email:");
        studentRepo.sortByEmail("asc").forEach(s -> 
            System.out.println("   - " + s.getFormattedName() + " (" + s.email() + ")"));
        
        // Сортування за датою зарахування (лямбда)
        System.out.println("\n👉 За датою зарахування:");
        studentRepo.sortByEnrollmentDate("desc").forEach(s -> 
            System.out.println("   - " + s.getFormattedName() + " (" + s.enrollmentDate() + ")"));
        
        // Сортування за тривалістю навчання (лямбда)
        System.out.println("\n👉 За тривалістю навчання (місяці):");
        studentRepo.sortByStudyDuration("desc").forEach(s -> 
            System.out.println("   - " + s.getFormattedName() + " (" + s.getStudyDurationMonths() + " міс.)"));
        
        // СОРТУВАННЯ КУРСІВ
        System.out.println("\n📚 СОРТУВАННЯ КУРСІВ:");
        
        // Природне сортування (Comparable) - за назвою
        System.out.println("👉 За назвою (природний порядок):");
        courseRepo.sortByIdentity("asc").forEach(c -> 
            System.out.println("   - " + c.name() + " (" + c.credits() + " кредитів)"));
        
        // Сортування за кредитами (лямбда)
        System.out.println("\n👉 За кредитами (зростання):");
        courseRepo.sortByCredits("asc").forEach(c -> 
            System.out.println("   - " + c.name() + " (" + c.credits() + " кредитів)"));
        
        // Сортування за кредитами (спадання) - method reference
        System.out.println("\n👉 За кредитами (спадання):");
        courseRepo.sortByCreditsDesc().forEach(c -> 
            System.out.println("   - " + c.name() + " (" + c.credits() + " кредитів)"));
        
        // Сортування за рівнем (method reference)
        System.out.println("\n👉 За рівнем:");
        courseRepo.sortByLevel("asc").forEach(c -> 
            System.out.println("   - " + c.name() + " (" + c.level().getUkrainianName() + ")"));
        
        // Сортування за датою початку (method reference)
        System.out.println("\n👉 За датою початку:");
        courseRepo.sortByStartDate("asc").forEach(c -> 
            System.out.println("   - " + c.name() + " (" + c.startDate() + ")"));
    }
    
    // Тестові дані
    private static List<Teacher> createTestTeachers() {
        try {
            return List.of(
                Teacher.createTeacherWithValidation("Іван", "Петров", LocalDate.of(1980, 5, 15), 15),
                Teacher.createTeacherWithValidation("Олена", "Сидорова", LocalDate.of(1975, 8, 10), 20),
                Teacher.createTeacherWithValidation("Марія", "Коваль", LocalDate.of(1985, 12, 20), 8),
                Teacher.createTeacherWithValidation("Андрій", "Мельник", LocalDate.of(1978, 3, 25), 12),
                Teacher.createTeacherWithValidation("Наталія", "Шевченко", LocalDate.of(1982, 7, 30), 10)
            );
        } catch (InvalidDataException e) {
            System.out.println("❌ Помилка створення тестових викладачів: " + e.getMessage());
            return List.of();
        }
    }
    
    private static List<Student> createTestStudents() {
        try {
            return List.of(
                Student.createStudentWithValidation("Марія", "Іванова", LocalDate.of(2000, 3, 20),
                    "maria@example.com", LocalDate.of(2023, 9, 1)),
                Student.createStudentWithValidation("Петро", "Коваленко", LocalDate.of(1999, 12, 5),
                    "petro@example.com", LocalDate.of(2023, 9, 1)),
                Student.createStudentWithValidation("Олександр", "Бондаренко", LocalDate.of(2001, 7, 15),
                    "olexandr@example.com", LocalDate.of(2024, 1, 15)),
                Student.createStudentWithValidation("Софія", "Ткаченко", LocalDate.of(2002, 1, 10),
                    "sofia@example.com", LocalDate.of(2023, 9, 1)),
                Student.createStudentWithValidation("Дмитро", "Лисенко", LocalDate.of(2000, 11, 25),
                    "dmitro@example.com", LocalDate.of(2024, 1, 15))
            );
        } catch (InvalidDataException e) {
            System.out.println("❌ Помилка створення тестових студентів: " + e.getMessage());
            return List.of();
        }
    }
    
    private static List<Course> createTestCourses() {
        try {
            return List.of(
                Course.createCourseWithValidation("Java Програмування", "Основи програмування на Java", 5,
                    LocalDate.now().plusDays(30), CourseLevel.BEGINNER),
                Course.createCourseWithValidation("Web Розробка", "Сучасна веб-розробка", 6,
                    LocalDate.now().plusDays(45), CourseLevel.INTERMEDIATE),
                Course.createCourseWithValidation("Data Science", "Аналіз даних з Python", 7,
                    LocalDate.now().plusDays(60), CourseLevel.ADVANCED),
                Course.createCourseWithValidation("Бази даних", "SQL та робота з базами даних", 4,
                    LocalDate.now().plusDays(75), CourseLevel.INTERMEDIATE),
                Course.createCourseWithValidation("Мобільна розробка", "Розробка додатків для iOS та Android", 6,
                    LocalDate.now().plusDays(90), CourseLevel.ADVANCED)
            );
        } catch (InvalidDataException e) {
            System.out.println("❌ Помилка створення тестових курсів: " + e.getMessage());
            return List.of();
        }
    }
    
    private static TeacherRepository createTeacherRepositoryWithTestData() {
        TeacherRepository repo = new TeacherRepository();
        repo.addAll(createTestTeachers());
        return repo;
    }
    
    private static StudentRepository createStudentRepositoryWithTestData() {
        StudentRepository repo = new StudentRepository();
        repo.addAll(createTestStudents());
        return repo;
    }
    
    private static CourseRepository createCourseRepositoryWithTestData() {
        CourseRepository repo = new CourseRepository();
        repo.addAll(createTestCourses());
        return repo;
    }
    
    // Інші методи залишаються без змін
    private static void demonstrateEnums() {
        Logger.info("Демонстрація роботи з enum");
        
        System.out.println("Рівні курсів:");
        for (CourseLevel level : CourseLevel.values()) {
            System.out.printf("   - %s: %s (рекомендовано %d кредитів)%n",
                            level, level.getUkrainianName(), level.getRecommendedCredits());
        }
    }
    
    private static void demonstrateRecords() {
        Logger.info("Демонстрація record класів");
        
        try {
            Teacher teacher = Teacher.createTeacherWithValidation(
                "Олена", "Сидорова", LocalDate.of(1975, 8, 10), 20);
            Student student = Student.createStudentWithValidation(
                "Петро", "Коваленко", LocalDate.of(1999, 12, 5),
                "petro@example.com", LocalDate.of(2023, 9, 1));
            
            System.out.println("Record об'єкти:");
            System.out.println("   - " + teacher);
            System.out.println("   - " + student);
            
        } catch (InvalidDataException e) {
            System.out.println("❌ Помилка створення record об'єктів: " + e.getMessage());
        }
    }
    
    private static void demonstrateSwitchExpressions() {
        Logger.info("Демонстрація switch expressions");
        
        try {
            Course javaCourse = Course.createCourseWithValidation(
                "Java Pro", "Просунута Java", 7, 
                LocalDate.now().plusDays(30), CourseLevel.ADVANCED);
            
            // Switch expressions з enum
            String courseRecommendation = switch(javaCourse.level()) {
                case BEGINNER -> "Рекомендується початківцям без попереднього досвіду";
                case INTERMEDIATE -> "Потрібні базові знання програмування";
                case ADVANCED -> {
                    String msg = "Необхідний досвід роботи з Java";
                    msg += " та знання ООП принципів";
                    yield msg;
                }
            };
            System.out.println("Switch expression приклад:");
            System.out.println("   - " + javaCourse.name() + ": " + courseRecommendation);
            
        } catch (InvalidDataException e) {
            System.out.println("❌ Помилка демонстрації switch expressions: " + e.getMessage());
        }
    }
    
    private static void demonstrateExceptionHandling() {
        Logger.info("Демонстрація обробки винятків");
        
        System.out.println("Тестування обробки некоректних даних:");
        
        try {
            Teacher invalidTeacher = Teacher.createTeacherWithValidation(
                "", "Петров", LocalDate.of(1980, 5, 15), 15);
            System.out.println("❌ Очікувалась помилка для викладача");
        } catch (InvalidDataException e) {
            System.out.println("✅ Виключення перехоплено: " + e.getMessage());
        }
    }
    
    private static void demonstrateTesting() {
        Logger.info("Демонстрація тестування");
        
        System.out.println("Тестування тепер запускається через Maven команду: mvn test");
        System.out.println("✅ JUnit 5 тести готові до запуску");
        System.out.println("✅ Використовуються параметризовані тести");
        System.out.println("✅ Тести перевіряють сортування та роботу репозиторіїв");
    }
}