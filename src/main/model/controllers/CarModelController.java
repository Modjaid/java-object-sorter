package main.model.controllers;

import java.util.Comparator;
import java.util.List;

import main.model.objects.Car;
import main.model.processors.CarProcessor;
import main.model.results.ValidationResult;

public class CarModelController implements ModelController<Car>{
    
    private final CarProcessor processor = new CarProcessor();

    @Override
    public ValidationResult importFromFile(String filePath) {
        return processor.importFromFile(filePath);
    }

    @Override
    public ValidationResult addLine(String line) { 
        // TODO: перенести логику в CarProcessor
        ValidationResult result = processor.importFromLines(List.of(line));
        return result;
    }

    @Override
    public ValidationResult generateRandom(int size) {
        return processor.generateCars(size);
    }

    @Override
    public List<Car> getObjects() {
        return processor.getCarsList();
    }


    @Override
    public void sortDefault() {
        processor.sortCars();
    }

    @Override
    public void sort(Comparator<Car> strategy) {
        processor.sortCars(strategy);
    }
}
