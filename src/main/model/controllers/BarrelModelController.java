package main.model.controllers;

import java.util.Comparator;
import java.util.List;

import main.model.objects.Barrel;
import main.model.results.ValidationResult;

public class BarrelModelController implements ModelController<Barrel>{
    // private final BarrelProcessor processor = new BarrelProcessor();


    // TODO делегировать логику на BarrelProcessor
    //  нужна реализация BarrelProcessor и BarrelParser 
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
    public List<Barrel> getObjects() {
        return List.of(); // заглушка
    } 

    @Override 
    public void sortDefault() {
    } 

    @Override 
    public void sort(Comparator<Barrel> strategy) {
    } 
}
