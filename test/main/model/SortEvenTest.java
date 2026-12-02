package main.model;

import main.model.entities.Barrel;
import main.model.parsers.BarrelParser;
import main.model.processors.EntityProcessor;
import main.model.randomGenerators.BarrelRandomGenerator;
import main.model.validators.BarrelValidator;
import org.w3c.dom.ls.LSOutput;

import java.util.List;

public class SortEvenTest {
    public static void main(String[] args) {
        EntityProcessor<Barrel> barrelProcessor = new EntityProcessor<>(
                new BarrelValidator(), new BarrelParser(), new BarrelRandomGenerator(), Barrel::getVolume);

        barrelProcessor.importFromFile("barrels.csv");

        List<String> lines = barrelProcessor.getItemsAsStrings();
        System.out.println("Оригинал:");
        for (String line : lines) {
            System.out.println(line);
        }

        barrelProcessor.sortEven();
        lines = barrelProcessor.getItemsAsStrings();

        System.out.println("\nСортировка sortEven:");
        for (String line : lines) {
            System.out.println(line);
        }

        barrelProcessor.sort();
        lines = barrelProcessor.getItemsAsStrings();

        System.out.println("\nНатуральная сортировка");
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
