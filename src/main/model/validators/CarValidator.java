package main.model.validators;

import main.model.results.ValidationResult;

import java.time.Year;
import java.util.List;

public class CarValidator implements Validator {

    @Override
    public ValidationResult validateLine(String line) {
        ValidationResult result = new ValidationResult();

        if (line == null || line.isBlank()) {
            result.addError("Пустая строка");
            return result;
        }

        String[] data = line.split(";", -1);

        if (data.length != 3) {
            result.addError("Неверный формат?! Формат: model;power;year");
            return result;
        }
        if (data[0].isBlank()) {
            result.addError("Модель не содержит значения");
        }
        if (!data[1].isBlank()) {
            try {
                int power = Integer.parseInt(data[1].trim());

                if (power < 0) {
                    result.addError("Мощность не можеть быть < 0");
                }

            } catch (NumberFormatException e) {
                result.addError("Мощность должна быть числовой");
            }
        }
        if (!data[2].isBlank()) {
            try {
                int year = Integer.parseInt(data[2].trim());

                if (year != 0 &&
                        (year < 1900 || year > Year.now().getValue())) {
                    result.addError("Год за пределами диапазона: 1900 - current year");
                }

            } catch (NumberFormatException e) {
                result.addError("Год не может содержать символы. Формат: xxxx");
            }
        }

        return result;
    }

    @Override
    public ValidationResult validateList(List<String> list) {
        ValidationResult result = new ValidationResult();

        for (int i = 0; i < list.size(); i++) {
            ValidationResult lineResult = validateLine(list.get(i));

            for (String error : lineResult.getErrors()) {
                result.addError("Line " + (i + 1) + ": " + error);
            }
        }

        return result;
    }
}