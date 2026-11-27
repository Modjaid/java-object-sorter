package main.model.controllers;

import java.util.Comparator;
import java.util.List;

import main.model.objects.Student;
import main.model.results.ValidationResult;

public class StudentModelController implements ModelController<Student>{
    // private final StudentProcessor processor = new StudentProcessor();

    // TODO делегировать логику на StudentProcessor
    //  нужна реализация StudentProcessor и StudentParser 
    @Override 
    public  ValidationResult importFromFile(String filePath) {
        return new ValidationResult(); // заглушка
    }
    @Override 
    public ValidationResult addLine(String line) {
        return new ValidationResult(); // заглушка
    } 

    @Override 
    public ValidationResult generateRandom(int size) {
        return new ValidationResult(); // заглушка
    } 

    @Override 
    public List<Student> getObjects() {
        return List.of(); // заглушка
    } 

    @Override 
    public void sortDefault() {
    } 

    @Override 
    public void sort(Comparator<Student> strategy) {
    } 

}