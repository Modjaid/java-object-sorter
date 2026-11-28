package main.model.processors;

import main.model.objects.Barrel;
import main.model.parsers.BarrelParser;
import main.model.randomGenerators.BarrelRandomGenerator;
import main.model.results.ValidationResult;
import main.model.sorting.MergeSort;
import main.model.validators.BarrelValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BarrelProcessor {
    private List<Barrel> barrels = new ArrayList<>();

    public ValidationResult importFromLines(List<String> lines) {
        ValidationResult result = new BarrelValidator().validateList(lines);
        if (result.hasErrors()) {
            return result;
        }

        BarrelParser barrelParser = new BarrelParser();
        barrels = barrelParser.parseLinesFrom(lines);

        return result;
    }

    public ValidationResult importFromFile(String fileName) {
        List<String> lines;
        try {
            Path path = Path.of(fileName);
            lines = Files.readAllLines(path);
        } catch (InvalidPathException | IOException e) {
            ValidationResult result = new ValidationResult();
            result.addError("Ошибка при чтении файла");
            return result;
        }

        return importFromLines(lines);
    }

    public List<String> getBarrels() {
        List<String> result = new ArrayList<>();
        for (Barrel barrel : barrels) {
            result.add(barrel.toString());
        }

        return result;
    }

    public void sortBarrels() {
        sortBarrels(Barrel::compareTo);
    }

    // processor.sortCars(Comparator.comparing(Car::getBrand));
    // processor.sortCars(Comparator.comparingInt(Car::getPower).reversed());
    public void sortBarrels(Comparator<Barrel> comparator) {
        List<Barrel> sortedBarrels = new ArrayList<>(barrels);
        MergeSort.sort(sortedBarrels, comparator);
        barrels = sortedBarrels;
    }

    public ValidationResult generateBarrels(int size) {
        ValidationResult result = new ValidationResult();
        if (size < 0) {
            result.addError("Размер списка не может быть отрицательным");
            return result;
        }

        barrels = new BarrelRandomGenerator().generateRandomList(size);
        return result;
    }
}
