package main.model.processors;

import main.model.objects.Student;
import main.model.parsers.StudentParser;
import main.model.randomGenerators.StudentRandomGenerator;
import main.model.results.ValidationResult;
import main.model.sorting.MergeSort;
import main.model.validators.StudentValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentProcessor {
    private List<Student> students = new ArrayList<>();

    public ValidationResult importFromLines(List<String> lines) {
        ValidationResult result = new StudentValidator().validateList(lines);
        if (result.hasErrors()) {
            return result;
        }

        StudentParser StudentParser = new StudentParser();
        students = StudentParser.parseLinesFrom(lines);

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

    public List<String> getStudents() {
        List<String> result = new ArrayList<>();
        for (Student Student : students) {
            result.add(Student.toString());
        }

        return result;
    }

    public void sortStudents() {
        sortStudents(Student::compareTo);
    }

    public void sortStudents(Comparator<Student> comparator) {
        List<Student> sortedStudents = new ArrayList<>(students);
        MergeSort.sort(sortedStudents, comparator);
        students = sortedStudents;
    }

    public ValidationResult generateStudents(int size) {
        ValidationResult result = new ValidationResult();
        if (size < 0) {
            result.addError("Размер списка не может быть отрицательным");
            return result;
        }

        students = new StudentRandomGenerator().generateRandomList(size);
        return result;
    }
}
