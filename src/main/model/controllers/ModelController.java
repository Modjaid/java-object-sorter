package main.model.controllers;

import main.model.results.ValidationResult;

import java.util.Comparator;
import java.util.List;

public interface ModelController<T> {
    ValidationResult importFromFile(String filePath);
    ValidationResult addLine(String line);
    ValidationResult generateRandom(int size);

    List<T> getObjects();

    void sortDefault();
    void sort(Comparator<T> strategy);
}
