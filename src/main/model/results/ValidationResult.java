package main.model.results;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

    private final List<String> errors = new ArrayList<>();
    public boolean hasErrors() {

        return !errors.isEmpty();

    }
    public void addError(String error) {

        errors.add(error);

    }
    public List<String> getErrors() {
        return List.copyOf(errors);
    }
}
