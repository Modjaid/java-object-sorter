package main.model.validators;

import main.model.results.ValidationResult;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class StudentValidatorTest {
    private final StudentValidator validator = new StudentValidator();
    //All Field PASS
    @Test
    public void shouldAcceptValidStudent() {
        ValidationResult result = validator.validateLine("12345;101;95.5");
        assertFalse(result.hasErrors());
    }
    //Empty Optional Field PASS
    @Test
    public void shouldAcceptStudentWithEmptyOptionalFields() {
        ValidationResult result = validator.validateLine("12345;;");
        assertFalse(result.hasErrors());
    }
    //Empty base Field PASS
    @Test
    public void shouldRejectEmptyRecordBookNumber() {
        ValidationResult result = validator.validateLine(";101;95.5");
        assertTrue(result.hasErrors());
    }
    // № группы номер ==0 PASS
    @Test
    public void shouldRejectZeroGroupNumber() {
        ValidationResult result = validator.validateLine("12345;0;95.5");
        assertTrue(result.hasErrors());
    }
}
