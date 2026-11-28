package main.model;

import main.model.processors.BarrelProcessor;
import main.model.processors.CarProcessor;
import main.model.processors.StudentProcessor;
import main.model.results.ValidationResult;

import java.util.List;

public class Model {
    private final CarProcessor carProcessor = new CarProcessor();
    private final BarrelProcessor barrelProcessor = new BarrelProcessor();
    private final StudentProcessor studentProcessor = new StudentProcessor();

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
        carProcessor.sortCars();
    }

    public void sortCars(String sortStrategy) {
        // carProcessor.sortCars();
    }

    public List<String> getBarrels() {
        return barrelProcessor.getBarrels();
    }

    public ValidationResult importBarrelsFromFile(String fileName) {
        return barrelProcessor.importFromFile(fileName);
    }

    public ValidationResult importBarrelsFromLines(List<String> lines) {
        return barrelProcessor.importFromLines(lines);
    }

    public ValidationResult generateBarrels(int size) {
        return barrelProcessor.generateBarrels(size);
    }

    public void sortBarrels() {
        barrelProcessor.sortBarrels();
    }

    public void sortBarrels(String sortStrategy) {
        // barrelProcessor.sortBarrels(comparator);
    }

    public List<String> getStudents() {
        return studentProcessor.getStudents();
    }

    public ValidationResult importStudentsFromFile(String fileName) {
        return studentProcessor.importFromFile(fileName);
    }

    public ValidationResult importStudentsFromLines(List<String> lines) {
        return studentProcessor.importFromLines(lines);
    }

    public ValidationResult generateStudents(int size) {
        return studentProcessor.generateStudents(size);
    }

    public void sortStudents() {
        studentProcessor.sortStudents();
    }

    public void sortStudents(String sortStrategy) {
        // studentProcessor.sortStudents(comparator);
    }
}
