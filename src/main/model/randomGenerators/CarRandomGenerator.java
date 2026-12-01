package main.model.randomGenerators;

import main.model.entities.Car;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public class CarRandomGenerator implements RandomGenerator<Car> {

    private static final int DEFAULT_MIN_POWER = 50;
    private static final int DEFAULT_MAX_POWER = 500;
    private static final int DEFAULT_MIN_YEAR = 1990;
    private static final int DEFAULT_MAX_YEAR = 2026;
    private static final String[] DEFAULT_MODELS = {
            "Lada", "Toyota", "BMW", "Audi", "Kia", "Volkswagen", "Hyundai", "Ford", "Renault"
    };

    private final int minPower;
    private final int maxPower;
    private final int minYear;
    private final int maxYear;
    private final String[] models;

    public CarRandomGenerator() {
        this(DEFAULT_MIN_POWER, DEFAULT_MAX_POWER,
                DEFAULT_MIN_YEAR, DEFAULT_MAX_YEAR,
                DEFAULT_MODELS);
    }

    public CarRandomGenerator(int minPower, int maxPower,
            int minYear, int maxYear,
            String[] models) {
        if (minPower > maxPower) {
            throw new IllegalArgumentException(
                    "Минимальная мощность (" + minPower + ") не может быть больше максимальной (" + maxPower + ")");
        }
        if (minYear > maxYear) {
            throw new IllegalArgumentException(
                    "Минимальный год (" + minYear + ") не может быть больше максимального (" + maxYear + ")");
        }
        if (models == null || models.length == 0) {
            throw new IllegalArgumentException("Список моделей не может быть пустым");
        }
        this.minPower = minPower;
        this.maxPower = maxPower;
        this.minYear = minYear;
        this.maxYear = maxYear;
        this.models = models.clone();
    }

    @Override
    public List<Car> generateRandomList(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер списка не может быть отрицательным: " + size);
        }

        return Stream.generate(this::generateOne)
                .limit(size)
                .toList();
    }

    private Car generateOne() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        String model = models[random.nextInt(models.length)];
        int power = random.nextInt(minPower, maxPower + 1);
        int year = random.nextInt(minYear, maxYear + 1);

        return new Car.Builder(model)
                .setPower(power)
                .setYearOfProduction(year)
                .build();
    }
}