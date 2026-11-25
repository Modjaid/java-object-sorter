package main.model.parsers;

import main.model.objects.Car;
import java.util.List;

public class CarParser implements Parser<Car> {

    @Override
    public Car parseLine(String line) {
        String[] data = line.split(";", -1);

        String model = data[0].trim();

        Car.Builder builder = new Car.Builder(model);

        if (!data[1].isBlank()) {
            builder.setPower(Integer.parseInt(data[1].trim()));
        }

        if (!data[2].isBlank()) {
            builder.setYearOfProduction(Integer.parseInt(data[2].trim()));
        }

        return builder.build();
    }

    @Override
    public List<Car> parseLinesFrom(List<String> lines) {
        return lines.stream()
                .map(this::parseLine)
                .toList();
    }
}
