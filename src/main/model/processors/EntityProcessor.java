package main.model.processors;

import main.model.parsers.Parser;
import main.model.randomGenerators.RandomGenerator;
import main.model.results.ValidationResult;
import main.model.sorting.MergeSort;
import main.model.validators.Validator;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.foreign.ValueLayout;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public final class EntityProcessor<T extends Comparable<T>> {
    private final Validator validator;
    private final Parser<T> parser;
    private final RandomGenerator<T> generator;

    private List<T> items = new ArrayList<>();

    public EntityProcessor(Validator validator,
                           Parser<T> parser,
                           RandomGenerator<T> generator) {
        this.validator = validator;
        this.parser = parser;
        this.generator = generator;
    }

    public ValidationResult importFromLines(List<String> lines) {
        ValidationResult result = validator.validateList(lines);
        if (result.hasErrors()) {
            return result;
        }

        items = parser.parseLinesFrom(lines);
        return result;
    }

    public ValidationResult importFromFile(String fileName) {
        List<String> lines;
        try {
            lines = Files.readAllLines(Path.of("src/main/resources/"+ fileName));
        } catch (InvalidPathException | IOException e) {
            ValidationResult result = new ValidationResult();
            result.addError("Ошибка при чтении файла");
            return result;
        }

        return importFromLines(lines);
    }

    public List<String> getItemsAsStrings() {
        List<String> result = new ArrayList<>(items.size());
        for (T item : items) {
            result.add(item.toString());
        }
        return result;
    }

    public List<T> getItems() {
        return List.copyOf(items);
    }

    public void sort() {
        List<T> sorted = new ArrayList<>(items);
        MergeSort.sort(sorted, Comparator.naturalOrder());
        items = sorted;
    }

    public void sort(Comparator<? super T> comparator) {
        List<T> sorted = new ArrayList<>(items);
        MergeSort.sort(sorted, comparator);
        items = sorted;
    }

    public ValidationResult generate(int size) {
        ValidationResult result = new ValidationResult();
        if (size < 0) {
            result.addError("Размер списка не может быть отрицательным");
            return result;
        }

        items = generator.generateRandomList(size);
        return result;
    }

    public void clear() {
        items.clear();
    }

    public void sort(int option) {

    }

    // returns -1 if string is invalid
    public int getCount(String element) {
        // validate string
        // if invalid return -1
        // create object from string
        // return number of occurrences of the object in items
        return 0;
    }

    public ValidationResult exportToFile(List<String> data) {
        ValidationResult result = new ValidationResult();
        Path filePath = Path.of("src/export/export.csv");
        // TODO надо ли парсить к изначальному виду, как в файлах.cvs?
        try {
            Files.write(filePath, data, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            result.addError("Ошибка записи в файл: " + e.getMessage());
        }
        return result;
    }
}