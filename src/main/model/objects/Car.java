package main.model.objects;

import java.util.Objects;

public final class Car implements Comparable<Car> {
    private final String model;
    private final int power;
    private final int yearOfProduction;

    private Car(Builder builder) {
        model = builder.model;
        power = builder.power;
        yearOfProduction = builder.yearOfProduction;
    }

    public String getModel() {
        return model;
    }

    public int getPower() {
        return power;
    }

    public int getYearOfProduction() {
        return yearOfProduction;
    }

    @Override
    public int compareTo(Car other) {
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
        return Objects.hash(model, power, yearOfProduction);
    }

    public static final class Builder {
        private final String model;
        private int power;
        private int yearOfProduction;

        public Builder(String model) {
            this.model = Objects.requireNonNull(model, "model");
        }

        public Builder setPower(int power) {
            this.power = power;
            return this;
        }

        public Builder setYearOfProduction(int yearOfProduction) {
            this.yearOfProduction = yearOfProduction;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}
