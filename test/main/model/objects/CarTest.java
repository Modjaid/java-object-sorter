package main.model.objects;

import main.model.objects.Car;

public class CarTest {
    public static void main(String[] args) {
        Car oneParameter = new Car.Builder(
                "BMW")
                .build();

        Car twoParameters1 = new Car.Builder(
                "Toyota")
                .setPower(9000)
                .build();

        Car twoParameters2 = new Car.Builder(
                "Toyota")
                .setYearOfProduction(1998)
                .build();

        Car threeParameters = new Car.Builder(
                "Lada")
                .setPower(1)
                .setYearOfProduction(1941)
                .build();

        System.out.println(oneParameter.getPower()); // 0 потому что не задан
    }
}
