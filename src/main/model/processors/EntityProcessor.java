package main.model.processors;

import main.model.parsers.Parser;
import main.model.randomGenerators.RandomGenerator;
import main.model.results.ValidationResult;
import main.model.sorting.MergeSort;
import main.model.validators.Validator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToDoubleFunction;

public final class EntityProcessor<T extends Comparable<T>> {
    private final Validator validator;
    private final Parser<T> parser;
    private final RandomGenerator<T> generator;
    private final ToDoubleFunction<T> evenSortField;

    private List<T> items = new ArrayList<>();

    public EntityProcessor(Validator validator,
                           Parser<T> parser,
                           RandomGenerator<T> generator,
                           ToDoubleFunction<T> evenSortField) {
        this.validator = validator;
        this.parser = parser;
        this.generator = generator;
        this.evenSortField = evenSortField;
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
            lines = Files.readAllLines(Path.of("src/resources/" + fileName));
        } catch (InvalidPathException | IOException e) {
            ValidationResult result = new ValidationResult();
            result.addError("Ошибка при чтении файла");
            return result;
        }

        return importFromLines(lines);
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

    public void sortEven() {
        List<T> evenItems = new ArrayList<>();
        for (T item : items) {
            if (evenSortField.applyAsDouble(item) % 2 == 0) {
                evenItems.add(item);
            }
        }

        MergeSort.sort(evenItems, Comparator.comparingDouble(evenSortField));

        List<T> result = new ArrayList<>(items);
        int nextEven = 0;
        for (int i = 0; i < result.size(); i++) {
            if (evenSortField.applyAsDouble(result.get(i)) % 2 == 0) {
                result.set(i, evenItems.get(nextEven++));
            }
        }
        items = result;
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
    public long getCount(String element) {
        ValidationResult result = validator.validateLine(element);
        if (result.hasErrors()) {
            result.getErrors().forEach(System.out::println);
        return -1;
        }
        T object = parser.parseLine(element);
        return items.parallelStream()
                .filter(item -> item.equals(object))
                .count();
    }
}
