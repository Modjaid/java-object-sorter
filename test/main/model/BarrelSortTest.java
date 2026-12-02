package main.model;

import main.model.entities.Barrel;
import main.model.parsers.BarrelParser;
import main.model.processors.EntityProcessor;
import main.model.randomGenerators.BarrelRandomGenerator;
import main.model.validators.BarrelValidator;

import java.util.List;

public class BarrelSortTest {

    public static void main(String[] args) {
        EntityProcessor<Barrel> processor = new EntityProcessor<>(
                new BarrelValidator(), new BarrelParser(), new BarrelRandomGenerator(), Barrel::getVolume);

        processor.importFromFile("barrels.csv");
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
