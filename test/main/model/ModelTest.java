package main.model;

import main.model.processors.CarProcessor;
import main.model.results.ValidationResult;

import java.util.List;

public class ModelTest {
    private final CarProcessor carProcessor = new CarProcessor();
    // здесь будут студент и бочка

    public List<String> getCars() {
        return carProcessor.getCars();
    }

    public ValidationResult importCarsFromFile(String fileName) {
        return carProcessor.importFromFile(fileName);
    }

    public ValidationResult importCarsFromLines(List<String> lines) {
        return carProcessor.importFromLines(lines);
    }

    public ValidationResult generateCars(int size) {
        return carProcessor.generateCars(size);
    }

    public void sortCars() {
        // carProcessor.sortCars();
    }

    public void sortCars(String sortStrategy) {
        // carProcessor.sortCars();
    }
}
