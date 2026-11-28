package main.model.validators;

import main.model.results.ValidationResult;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BarrelValidatorTest {
    private final BarrelValidator validator = new BarrelValidator();

    //Заполненные поля /PASS
    @Test
    public void shouldAcceptValidBarrel() {
        ValidationResult result = validator.validateLine("222.5;Water;Steel");
        assertFalse(result.hasErrors());
    }

    //isNull необязательные поля /PASS
    @Test
    public void shouldAcceptBarrelWithEmptyOptionalFields() {
        ValidationResult result = validator.validateLine("100;;");
        assertFalse(result.hasErrors());
    }

    //Обязательное поле model == 0  /PASS
    @Test
    public void shouldRejectZeroVolume() {
        ValidationResult result = validator.validateLine("0;Water;Steel");
        assertTrue(result.hasErrors());
    }
    //isNull обязательное поле /PASS
    @Test
    public void shouldRejectNullVolume() {
        ValidationResult result = validator.validateLine(";Water;Steel");
        assertTrue(result.hasErrors());
    }

    //Цифры,символы в Содержимом /PASS
    @Test
    public void shouldRejectDigitsInStoredMaterial() {
        ValidationResult result = validator.validateLine("100;Water123;Steel");
        assertTrue(result.hasErrors());
    }
}
