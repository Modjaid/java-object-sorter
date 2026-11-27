package main.model.processors;

import main.model.objects.Car;
import main.model.parsers.CarParser;
import main.model.readers.FileReader;
import main.model.results.ValidationResult;
import main.model.sorting.MergeSort;
import main.model.validators.CarValidator;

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
        // TODO: Разобрать стоит ли различать отсутствие файла и другие ошибки чтения.
        // отдельно учитывать некорректный путь. InvalidPathException - не впадает в область IOException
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

    public List<Car> getCarsList() {
        return List.copyOf(cars);
    }

    public void sortCars() {
        sortCars(Car::compareTo);
    }

    // processor.sortCars(Comparator.comparing(Car::getBrand));
    // processor.sortCars(Comparator.comparingInt(Car::getPower).reversed());
    public void sortCars(Comparator<Car> comparator) {
        List<Car> sortedCars = new ArrayList<>(cars);
        MergeSort.sort(sortedCars, comparator);
        cars = sortedCars;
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
