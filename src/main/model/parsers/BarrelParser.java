package main.model.parsers;

import main.model.entities.Barrel;
import java.util.List;

public class BarrelParser implements Parser<Barrel> {

    @Override
    public Barrel parseLine(String line) {
        String[] data = line.split(";", -1);
        double volume = Double.parseDouble(data[0].trim());

        Barrel.Builder builder = new Barrel.Builder(volume);

        if (!data[1].isBlank()) {
            builder.setStoredMaterial(data[1].trim());
        }

        if (!data[2].isBlank()) {
            builder.setMaterialMadeOf(data[2].trim());
        }
        return builder.build();
    }

    @Override
    public List<Barrel> parseLinesFrom(List<String> lines) {
        return lines.stream()
                .map(this::parseLine)
                .toList();
    }
}
