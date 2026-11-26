package main.validators;

import main.results.ValidationResult;

import java.util.List;

public class BarrelValidator implements Validator {
    //проверяем 2-3 поля на цифры,пробелы,символы ?
    private boolean isValidText(String value) {
        if (value.isBlank()) {
            return true;
        }

        return value.matches("[\\p{L} ]+");
    }
    @Override
    public ValidationResult validateLine(String line) {
        ValidationResult result = new ValidationResult();

        if (line == null || line.isBlank()) {
            result.addError("Строка пустая");
            return result;
        }

        String[] data = line.split(";", -1);

        if (data.length != 3) {
            result.addError("Неверный формат?! Формат: объем;содержимое;метериал");
            return result;
        }
        if (data[0].isBlank()) {
            result.addError("Объем не может быть пустым");
        } else {
            try {
                double volume = Double.parseDouble(data[0].trim());

                if (!Double.isFinite(volume) || volume <= 0) {
                    result.addError(" Объем не может быть <= 0");
                }
            } catch (NumberFormatException e) {
                result.addError("Объем должен иметь числовое значение / Пример: 12.5");
            }
        }
        if (!isValidText(data[1])) {
            result.addError("Без цифр,символов,пробелов / Пример: water");
        }
        if (!isValidText(data[2])) {
            result.addError("Без цифр,символов,пробелов / Пример: plastik");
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

