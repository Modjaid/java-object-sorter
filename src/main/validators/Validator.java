package main.validators;

import main.results.ValidationResult;
import java.util.List;

    public interface Validator {

        ValidationResult validateLine(String line);
        ValidationResult validateList(List<String> list);

    }