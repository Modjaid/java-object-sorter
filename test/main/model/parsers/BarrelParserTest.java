package main.model.parsers;

import main.model.entities.Barrel;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class BarrelParserTest {

    private final BarrelParser parser = new BarrelParser();
    @Test
    public void shouldParseValidBarrel() {
        Barrel expected = new Barrel.Builder(200)
                .setStoredMaterial("Wine")
                .setMaterialMadeOf("Oak")
                .build();

        Barrel actual = parser.parseLine("200;Wine;Oak");
        assertEquals(expected, actual);
    }
    @Test
    public void shouldParseBarrelWithEmptyOptionalFields() {
        Barrel expected = new Barrel.Builder(100).build();
        Barrel actual = parser.parseLine("100;;");
        assertEquals(expected, actual);
    }
    @Test
    public void shouldParseListOfBarrels() {
        List<Barrel> expected = List.of(
                new Barrel.Builder(200.5)
                        .setStoredMaterial("Wine")
                        .setMaterialMadeOf("Oak")
                        .build(),
                new Barrel.Builder(100)
                        .setStoredMaterial("Wine")
                        .setMaterialMadeOf("Steel")
                        .build()
        );

        List<Barrel> actual = parser.parseLinesFrom(
                List.of("200.5;Wine;Oak", "100;Wine;Steel")
        );

        assertEquals(expected, actual);
    }
    @Test
    public void shouldReturnEmptyListForEmptyInput() {
        assertTrue(parser.parseLinesFrom(List.of()).isEmpty());
    }
}