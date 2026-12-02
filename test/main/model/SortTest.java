package main.model;

import main.model.entities.Car;
import main.model.parsers.CarParser;
import main.model.processors.EntityProcessor;
import main.model.randomGenerators.CarRandomGenerator;
import main.model.validators.CarValidator;

import java.util.List;

public class SortTest {

    public static void main(String[] args) {
        EntityProcessor<Car> carProcessor = new EntityProcessor<>(
                new CarValidator(), new CarParser(), new CarRandomGenerator(), Car::getPower);

        carProcessor.importFromFile("src/resources/cars.csv");
        List<String> lines = carProcessor.getItemsAsStrings();
        for (String line : lines) {
            System.out.println(line);
        }

        carProcessor.sort();

        System.out.println();

        lines = carProcessor.getItemsAsStrings();
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
