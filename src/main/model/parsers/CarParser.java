package main.model.parsers;

import main.model.objects.Car;

import java.util.List;
import java.util.Scanner;

public class CarParser implements Parser<Car> {

    private final Scanner scanner;

    public CarParser(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Car parseLine(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Строка пустая");
        }

        String[] data = line.split(";", -1);

        if (data.length != 3) {
            throw new IllegalArgumentException(
                    "Неверный формат данных/ Пример: model;power;year"
            );
        }

        String model = data[0].trim();

        if (model.isEmpty()) {
            throw new IllegalArgumentException("Модель не должна быть пустой!");
        }

        int power = Integer.parseInt(data[1].trim());
        int year = Integer.parseInt(data[2].trim());
// Валидаторы необязательных полей
        // validatePower(power);
        // validateYear(year);

        return new Car.Builder(model)
                .setPower(power)
                .setYearOfProduction(year)
                .build();
    }
    public List<Car> parseLinesFrom(List<String> lines) {
        return lines.stream()
                .map(line -> {
                    try {
                        return parseLine(line);
                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Неверная строка " + e.getMessage()
                        );
                        return null;
                    }
                })
                .filter(car -> car != null)
                .toList();
    }
}
