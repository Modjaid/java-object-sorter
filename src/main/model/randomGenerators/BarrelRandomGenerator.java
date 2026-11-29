package main.model.randomGenerators;

import main.model.entities.Barrel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class BarrelRandomGenerator implements RandomGenerator<Barrel> {

    private static final double DEFAULT_MIN_VOLUME = 10.0;
    private static final double DEFAULT_MAX_VOLUME = 200.0;
    private static final String[] DEFAULT_STORED_MATERIALS = {
            "Water", "Gasoline", "Oil", "Wine", "Milk", "Acid"
    };
    private static final String[] DEFAULT_MATERIALS_MADE_OF = {
            "Wood", "Metal", "Plastic", "Glass", "Stainless Steel"
    };

    private final double minVolume;
    private final double maxVolume;
    private final String[] storedMaterials;
    private final String[] materialsMadeOf;

    public BarrelRandomGenerator() {
        this(DEFAULT_MIN_VOLUME, DEFAULT_MAX_VOLUME,
                DEFAULT_STORED_MATERIALS, DEFAULT_MATERIALS_MADE_OF);
    }

    public BarrelRandomGenerator(double minVolume, double maxVolume,
            String[] storedMaterials, String[] materialsMadeOf) {
        if (minVolume > maxVolume) {
            throw new IllegalArgumentException("minVolume > maxVolume");
        }
        if (storedMaterials == null || storedMaterials.length == 0) {
            throw new IllegalArgumentException("storedMaterials must not be empty");
        }
        if (materialsMadeOf == null || materialsMadeOf.length == 0) {
            throw new IllegalArgumentException("materialsMadeOf must not be empty");
        }
        this.minVolume = minVolume;
        this.maxVolume = maxVolume;
        this.storedMaterials = storedMaterials.clone();
        this.materialsMadeOf = materialsMadeOf.clone();
    }

    @Override
    public List<Barrel> generateRandomList(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер списка не может быть отрицательным: " + size);
        }

        List<Barrel> barrels = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            barrels.add(generateOne());
        }
        return barrels;
    }

    private Barrel generateOne() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        double volume = minVolume + (maxVolume - minVolume) * random.nextDouble();
        volume = Math.round(volume * 100.0) / 100.0;
        String storedMaterial = storedMaterials[random.nextInt(storedMaterials.length)];
        String materialMadeOf = materialsMadeOf[random.nextInt(materialsMadeOf.length)];

        return new Barrel.Builder(volume)
                .setStoredMaterial(storedMaterial)
                .setMaterialMadeOf(materialMadeOf)
                .build();
    }
}