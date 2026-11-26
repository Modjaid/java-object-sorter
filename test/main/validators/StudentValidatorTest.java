package main.validators;

import main.results.ValidationResult;
import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

class StudentValidatorTest {
    private final StudentValidator validator = new StudentValidator();
    //All Field PASS
    @Test
    void shouldAcceptValidStudent() {
        ValidationResult result =
                validator.validateLine("12345;101;95.5");

        assertFalse(result.hasErrors());
    }
    //Empty Optional Field PASS
    @Test
    void shouldAcceptStudentWithEmptyOptionalFields() {
        ValidationResult result =
                validator.validateLine("12345;;");

        assertFalse(result.hasErrors());
    }
    //Empty base Field PASS
    @Test
    void shouldRejectEmptyRecordBookNumber() {
        ValidationResult result =
                validator.validateLine(";101;95.5");

        assertTrue(result.hasErrors());
    }
    // № группы номер ==0 PASS
    @Test
    void shouldRejectZeroGroupNumber() {
        ValidationResult result =
                validator.validateLine("12345;0;95.5");

        assertTrue(result.hasErrors());
    }
}
