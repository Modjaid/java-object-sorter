package main.model.entities;

import java.util.Comparator;
import java.util.Objects;

public final class Barrel implements Comparable<Barrel> {
    private final double volume;
    private final String storedMaterial;
    private final String materialMadeOf;

    private Barrel(Builder builder) {
        volume = builder.volume;
        storedMaterial = builder.storedMaterial;
        materialMadeOf = builder.materialMadeOf;
    }

    public double getVolume() {
        return volume;
    }

    public String getStoredMaterial() {
        return storedMaterial;
    }

    public String getMaterialMadeOf() {
        return materialMadeOf;
    }

    @Override
    public int compareTo(Barrel other) {
        int byVolume = Double.compare(volume, other.volume);
        if (byVolume != 0) {
            return byVolume;
        }

        int byStoredMaterial = Comparator.nullsFirst(Comparator.<String>naturalOrder())
                .compare(storedMaterial, other.storedMaterial);
        if (byStoredMaterial != 0) {
            return byStoredMaterial;
        }

        return Comparator.nullsFirst(Comparator.<String>naturalOrder())
                .compare(materialMadeOf, other.materialMadeOf);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Barrel barrel)) {
            return false;
        }

        return Double.compare(volume, barrel.volume) == 0
                && Objects.equals(storedMaterial, barrel.storedMaterial)
                && Objects.equals(materialMadeOf, barrel.materialMadeOf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(volume, storedMaterial, materialMadeOf);
    }

    @Override
    public String toString() {
        return "Barrel{" +
                "volume=" + volume +
                ", storedMaterial='" + storedMaterial + '\'' +
                ", materialMadeOf='" + materialMadeOf + '\'' +
                '}';
    }

    public static final class Builder {
        private final double volume;
        private String storedMaterial;
        private String materialMadeOf;

        public Builder(double volume) {
            this.volume = volume;
        }

        public Builder setStoredMaterial(String storedMaterial) {
            this.storedMaterial = storedMaterial;
            return this;
        }

        public Builder setMaterialMadeOf(String materialMadeOf) {
            this.materialMadeOf = materialMadeOf;
            return this;
        }

        public Barrel build() {
            return new Barrel(this);
        }
    }
}
