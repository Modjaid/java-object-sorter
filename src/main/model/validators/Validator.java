package main.model.validators;

import main.model.results.ValidationResult;

import java.util.List;

    public interface Validator {

        ValidationResult validateLine(String line);
        ValidationResult validateList(List<String> list);

    }