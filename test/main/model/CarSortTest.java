package main.model;

import main.model.entities.Car;
import main.model.parsers.CarParser;
import main.model.processors.EntityProcessor;
import main.model.randomGenerators.CarRandomGenerator;
import main.model.validators.CarValidator;

import java.util.List;

public class CarSortTest {

    public static void main(String[] args) {
        EntityProcessor<Car> carProcessor = new EntityProcessor<>(
                new CarValidator(), new CarParser(), new CarRandomGenerator(), Car::getPower);

        carProcessor.importFromFile("cars.csv");
        List<String> lines = carProcessor.getItemsAsStrings();

        System.out.println("Оригинал:");
        for (String line : lines) {
            System.out.println(line);
        }

        carProcessor.sort();
        lines = carProcessor.getItemsAsStrings();

        System.out.println("\nОтсортированный список:");
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
