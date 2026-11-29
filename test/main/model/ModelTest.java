package main.model;

import main.model.entities.Car;
import main.model.parsers.CarParser;
import main.model.processors.EntityProcessor;
import main.model.randomGenerators.CarRandomGenerator;
import main.model.results.ValidationResult;
import main.model.validators.CarValidator;

import java.util.List;

public class ModelTest {
    private final EntityProcessor<Car> carProcessor = new EntityProcessor<>(
            new CarValidator(), new CarParser(), new CarRandomGenerator());
    // здесь будут студент и бочка

    public List<String> getCars() {
        return carProcessor.getItemsAsStrings();
    }

    public ValidationResult importCarsFromFile(String fileName) {
        return carProcessor.importFromFile(fileName);
    }

    public ValidationResult importCarsFromLines(List<String> lines) {
        return carProcessor.importFromLines(lines);
    }

    public ValidationResult generateCars(int size) {
        return carProcessor.generate(size);
    }

    public void sortCars() {
        // carProcessor.sortCars();
    }

    public void sortCars(String sortStrategy) {
        // carProcessor.sortCars();
    }
}
