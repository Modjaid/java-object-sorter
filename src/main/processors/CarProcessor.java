package main.processors;

import main.objects.Car;
import main.parsers.CarParser;
import main.readers.FileReader;
import main.results.ValidationResult;
import main.validators.CarValidator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CarProcessor {
    private List<Car> cars = new ArrayList<>();

    public ValidationResult importFromLines(List<String> lines) {
        ValidationResult result = new CarValidator().validateList(lines);
        if (result.hasErrors()) {
            return result;
        }

        CarParser carParser = new CarParser();
        cars = carParser.parseLinesFrom(lines);

        return result;
    }

    public ValidationResult importFromFile(String fileName) {
        ValidationResult result = new ValidationResult();

        FileReader reader = new FileReader();
        List<String> lines;
        try {
            lines = reader.readFromFile(fileName);
        } catch (IOException e) {
            result.addError("Файл не найден");
            return result;
        }

        return importFromLines(lines);
    }

    public List<String> getCars() {
        List<String> result = new ArrayList<>();
        for (Car car : cars) {
            result.add(car.toString());
        }

        return result;
    }

    public void sortCars() {
        // sort cars
    }

//    processor.sortCars(Comparator.comparing(Car::getBrand));
//    processor.sortCars(Comparator.comparingInt(Car::getPower).reversed());
    public void sortCars(Comparator<Car> strategy) {
        // сортируем со стратегией
    }

    public ValidationResult generateCars(int size) {
        ValidationResult result = new ValidationResult();
        if (size < 0) {
            result.addError("Размер списка не может быть отрицательным");
            return result;
        }

        // cars = new CarGenerator.generate(size);
        return result;
    }
}
