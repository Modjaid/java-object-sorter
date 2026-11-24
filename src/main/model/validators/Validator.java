package main.model.validators;

import main.model.results.ValidationResult;

import java.util.List;

public interface Validator {
    ValidationResult validate(String line);
    ValidationResult validateFrom(List<String> list);
}
