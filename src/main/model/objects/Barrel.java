package main.model.objects;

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
        //позже реализую
        return 0;
    }

    @Override
    public boolean equals(Object other) {
        //позже реализую
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(volume, storedMaterial, materialMadeOf);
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
