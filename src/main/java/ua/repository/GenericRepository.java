package ua.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import ua.util.Logger;

public class GenericRepository<T> {
    private final List<T> entities;
    private final String entityName;
    
    public GenericRepository(String entityName) {
        this.entities = new ArrayList<>();
        this.entityName = entityName;
        Logger.info("Створено репозиторій для: " + entityName);
    }
    
    public void add(T entity) {
        entities.add(entity);
        Logger.info("Додано об'єкт до репозиторію " + entityName + ": " + entity);
    }
    
    public void addAll(Collection<T> entitiesToAdd) {
        entities.addAll(entitiesToAdd);
        Logger.info("Додано " + entitiesToAdd.size() + " об'єктів до репозиторію " + entityName);
    }
    
    public List<T> findAll() {
        return new ArrayList<>(entities);
    }
    
    public List<T> find(Predicate<T> predicate) {
        List<T> result = entities.stream()
            .filter(predicate)
            .collect(Collectors.toList());
        Logger.info("Знайдено " + result.size() + " об'єктів у репозиторії " + entityName);
        return result;
    }
    
    // Сортування за природним порядком (Comparable)
    public List<T> sortByIdentity(String order) {
        Logger.info("Сортування " + entityName + " за природним порядком: " + order);
        
        List<T> sorted = new ArrayList<>(entities);
        
        if ("asc".equalsIgnoreCase(order)) {
            sorted.sort(null); // Використовує Comparable
            Logger.info("Відсортовано за зростанням (природний порядок)");
        } else if ("desc".equalsIgnoreCase(order)) {
            sorted.sort(Collections.reverseOrder());
            Logger.info("Відсортовано за спаданням (природний порядок)");
        } else {
            Logger.warning("Невідомий порядок сортування: " + order);
        }
        
        return sorted;
    }
    
    // Сортування за довільним компаратором
    public List<T> sortBy(Comparator<T> comparator, String order) {
        Logger.info("Сортування " + entityName + " за спеціальним компаратором: " + order);
        
        List<T> sorted = new ArrayList<>(entities);
        Comparator<T> actualComparator = comparator;
        
        if ("desc".equalsIgnoreCase(order)) {
            actualComparator = comparator.reversed();
        }
        
        sorted.sort(actualComparator);
        Logger.info("Відсортовано " + sorted.size() + " об'єктів");
        return sorted;
    }
    
    public int size() {
        return entities.size();
    }
    
    public boolean isEmpty() {
        return entities.isEmpty();
    }
    
    public void clear() {
        entities.clear();
        Logger.info("Очищено репозиторій " + entityName);
    }
}