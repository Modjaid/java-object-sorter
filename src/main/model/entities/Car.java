package main.model.entities;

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
        int byModel = model.compareTo(other.model);
        if (byModel != 0) {
            return byModel;
        }

        int byPower = Integer.compare(power, other.power);
        if (byPower != 0) {
            return byPower;
        }

        return Integer.compare(yearOfProduction, other.yearOfProduction);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Car car)) {
            return false;
        }

        return model.equals(car.model)
                && power == car.power
                && yearOfProduction == car.yearOfProduction;
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, power, yearOfProduction);
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", power=" + power +
                ", yearOfProduction=" + yearOfProduction +
                '}';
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
