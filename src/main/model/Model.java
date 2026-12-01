package main.model;

import main.model.entities.*;
import main.model.parsers.*;
import main.model.randomGenerators.*;
import main.model.validators.*;
import main.model.processors.EntityProcessor;
import main.model.results.ValidationResult;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Model {

    private final EntityProcessor<Car> carProcessor = new EntityProcessor<>(
            new CarValidator(), new CarParser(), new CarRandomGenerator());
    private final EntityProcessor<Barrel> barrelProcessor = new EntityProcessor<>(
            new BarrelValidator(), new BarrelParser(), new BarrelRandomGenerator());
    private final EntityProcessor<Student> studentProcessor = new EntityProcessor<>(
            new StudentValidator(), new StudentParser(), new StudentRandomGenerator());

    private final Map<Entity, EntityProcessor<?>> processors = new HashMap<>();

    public Model() {
        processors.put(Entity.CAR, carProcessor);
        processors.put(Entity.BARREL, barrelProcessor);
        processors.put(Entity.STUDENT, studentProcessor);
    }

    public List<Entity> getEntities() {
        return List.of(Entity.values());
    }

    public List<String> getItems(Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        return processor.getItemsAsStrings();
    }

    public ValidationResult importFromFile(String fileName, Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        return processor.importFromFile(fileName);
    }

    public ValidationResult importFromLines(List<String> lines, Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        return processor.importFromLines(lines);
    }

    public ValidationResult generate(int size, Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        return processor.generate(size);
    }

    public void sort(Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        processor.sort();
    }

    public void sort(int option, Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        // processor.sort(Comparator)
    }

    public void sortEven(Entity entity) {
        switch (entity) {
            case CAR -> carProcessor.sortEvenBy(Car::getPower);
            case BARREL -> barrelProcessor.sortEvenBy(Barrel::getVolume);
            case STUDENT -> studentProcessor.sortEvenBy(Student::getRecordBookNumber);
        }
    }

    public void clear(Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        processor.clear();
    }

    // returns -1 if string is invalid
    public int getCount(String element, Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        return processor.getCount(element);
    }

    private EntityProcessor<?> getProcessor(Entity entity) {
        EntityProcessor<?> processor = processors.get(entity);
        if (processor == null) {
            throw new IllegalArgumentException("No such entity");
        }
        return processor;
    }
}
