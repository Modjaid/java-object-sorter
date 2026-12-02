package main.model.validators;

import main.model.results.ValidationResult;
import java.util.List;

public class StudentValidator implements Validator {

    @Override
    public ValidationResult validateLine(String line) {
        ValidationResult result = new ValidationResult();

        if (line == null || line.isBlank()) {
            result.addError("Строка пустая");
            return result;
        }

        String[] data = line.split(";", -1);

        if (data.length != 3) {
            result.addError("Неверный формат?! Формат: № зачетной книги;№ группы;Ср.бал");
            return result;
        }
        if (data[0].isBlank()) {
            result.addError("№ зачетной кники не может быть пустым");
        } else {
            try {
                int recordBookNumber = Integer.parseInt(data[0].trim());

                if (recordBookNumber <= 0) {
                    result.addError(" № зачетной книги не может быть <= 0");
                }
            } catch (NumberFormatException e) {
                result.addError("№ зачетной книги должен имееть числовой формат");
            }
        }
        if (!data[1].isBlank()) {
            try {
                int groupNumber = Integer.parseInt(data[1].trim());

                if (groupNumber <= 0) {
                    result.addError("№ группы должен быть > 0");
                }
            } catch (NumberFormatException e) {
                result.addError("Недопустимый формат / Пример: 123..");
            }
        }
        if (!data[2].isBlank()) {
            try {
                double averageScore = Double.parseDouble(data[2].trim());

                if (!Double.isFinite(averageScore) || averageScore < 0 || averageScore > 100) {
                    result.addError("Среднее значение должно  быть в диапазоне 0-100");
                }
            } catch (NumberFormatException e) {
                result.addError("Недопустимый формат / Пример: 85.7 ");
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

