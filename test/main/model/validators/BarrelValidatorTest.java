package main.model.validators;

import main.model.results.ValidationResult;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BarrelValidatorTest {
    private final BarrelValidator validator = new BarrelValidator();
    @Test
    public void shouldAcceptValidBarrel() {
        ValidationResult result = validator.validateLine("222.5;Water;Steel");
        assertFalse(result.hasErrors());
    }
    @Test
    public void shouldAcceptBarrelWithEmptyOptionalFields() {
        ValidationResult result = validator.validateLine("100;;");
        assertFalse(result.hasErrors());
    }
    @Test
    public void shouldRejectZeroVolume() {
        ValidationResult result = validator.validateLine("0;Water;Steel");
        assertTrue(result.hasErrors());
    }
    @Test
    public void shouldRejectNullVolume() {
        ValidationResult result = validator.validateLine(";Water;Steel");
        assertTrue(result.hasErrors());
    }
    @Test
    public void shouldRejectDigitsInStoredMaterial() {
        ValidationResult result = validator.validateLine("100;Water123;Steel");
        assertTrue(result.hasErrors());
    }
}
