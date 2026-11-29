package main.model.parsers;

import main.model.entities.Car;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CarParserTest {

    private final CarParser parser = new CarParser();
//Сравнение двух обьектов - все поля /PASS
    @Test
    public void shouldParseValidCar() {
        Car expected = new Car.Builder("LADA")
                .setPower(150)
                .setYearOfProduction(2026)
                .build();

        Car actual = parser.parseLine("LADA;150;2026");
        assertEquals(expected, actual);
    }
    //Сравнение обьектов с пустыми необязательными полями /PASS
    @Test
   public void shouldParseCarWithEmptyOptionalFields() {
        Car expected = new Car.Builder("Toyota").build();
        Car actual = parser.parseLine("Toyota;;");
        expected.equals(actual);
    }
    //Парс строк с двух обьектов /PASS
    @Test
    public void shouldParseListOfCars() {
        List<Car> expected = List.of(
                new Car.Builder("BMW")
                        .setPower(250)
                        .setYearOfProduction(2020)
                        .build(),
                new Car.Builder("Toyota")
                        .setPower(150)
                        .setYearOfProduction(2018)
                        .build()
        );

        List<Car> actual = parser.parseLinesFrom(
                List.of("BMW;250;2020", "Toyota;150;2018"));

        expected.equals(actual);
    }
    //Чтение на пустые строки /PASS
    @Test
    public void shouldReturnEmptyListForEmptyInput() {
        List<Car> actual = parser.parseLinesFrom(List.of());
        assertTrue(actual.isEmpty());
    }
}