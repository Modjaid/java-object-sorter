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

    private final Map<Entity, EntityProcessor<?>> processors = new HashMap<>();

    public Model() {
        processors.put(Entity.CAR, new EntityProcessor<>(
                new CarValidator(), new CarParser(), new CarRandomGenerator()));
        processors.put(Entity.BARREL, new EntityProcessor<>(
                new BarrelValidator(), new BarrelParser(), new BarrelRandomGenerator()));
        processors.put(Entity.STUDENT, new EntityProcessor<>(
                new StudentValidator(), new StudentParser(), new StudentRandomGenerator()));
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

    public ValidationResult exportToFile(List<String> data, Entity entity) {
        EntityProcessor<?> processor = getProcessor(entity);
        return processor.exportToFile(data);
    }
}
