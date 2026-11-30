package main.model.validators;

import main.model.results.ValidationResult;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class StudentValidatorTest {
    private final StudentValidator validator = new StudentValidator();
    @Test
    public void shouldAcceptValidStudent() {
        ValidationResult result = validator.validateLine("12345;101;95.5");
        assertFalse(result.hasErrors());
    }
    @Test
    public void shouldAcceptStudentWithEmptyOptionalFields() {
        ValidationResult result = validator.validateLine("12345;;");
        assertFalse(result.hasErrors());
    }
    @Test
    public void shouldRejectEmptyRecordBookNumber() {
        ValidationResult result = validator.validateLine(";101;95.5");
        assertTrue(result.hasErrors());
    }
    @Test
    public void shouldRejectZeroGroupNumber() {
        ValidationResult result = validator.validateLine("12345;0;95.5");
        assertTrue(result.hasErrors());
    }
}
