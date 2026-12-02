package main.model;

import main.model.entities.Student;
import main.model.parsers.StudentParser;
import main.model.processors.EntityProcessor;
import main.model.randomGenerators.StudentRandomGenerator;
import main.model.validators.StudentValidator;

import java.util.List;

public class StudentSortTest {

    public static void main(String[] args) {
        EntityProcessor<Student> processor = new EntityProcessor<>(
                new StudentValidator(), new StudentParser(), new StudentRandomGenerator(), Student::getRecordBookNumber);

        processor.importFromFile("students.csv");
        List<String> lines = processor.getItemsAsStrings();

        System.out.println("Оригинал:");
        for (String line : lines) {
            System.out.println(line);
        }

        processor.sort();
        lines = processor.getItemsAsStrings();

        System.out.println("\nОтсортированный список:");
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
