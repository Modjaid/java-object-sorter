package main.model.validators;

import main.model.results.ValidationResult;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CarValidatorTest {

    private final CarValidator validator = new CarValidator();
   //Заполненные поля /PASS
    @Test
    public void shouldAcceptValidCar() {
        ValidationResult result = validator.validateLine("GMC;1;1901");
        assertFalse(result.hasErrors());
    }
    //isNull необязательные поля /PASS
    @Test
    public void shouldAcceptCarWithEmptyOptionalFields() {
        ValidationResult result = validator.validateLine("Toyota;;");
        assertFalse(result.hasErrors());
    }
    //Обязательное поле model isNull /PASS
    @Test
    public void shouldRejectEmptyModel() {
        ValidationResult result = validator.validateLine(";140;2013");
        assertTrue(result.hasErrors());
    }
    //Отрицательное число мощности /PASS
    @Test
    public void shouldRejectNegativePower() {
        ValidationResult result = validator.validateLine("Lada;-100;2025");
        assertTrue(result.hasErrors());
    }
}