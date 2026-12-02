package main.ui;

import main.model.Model;
import main.model.entities.Entity;
import main.model.results.ValidationResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {

    private final Model model;
    Scanner scanner = new Scanner(System.in);

    public UserInterface(Model model) {
        this.model = model;
    }

    public void start() {
        while (true) {
        printMenuEntities();
            String input = scanner.nextLine();
            switch (input) {
                case "1" -> {
                    startMenu(Entity.CAR);
                }
                case "2" -> {
                    startMenu(Entity.STUDENT);
                }
                case "3" -> {
                    startMenu(Entity.BARREL);
                }
                case "0" -> {
                    scanner.close();
                    break;
                }
            }

        }
    }

    private void startMenu(Entity entity) {
        while (true) {
            printCarMenu();
            if (!scanner.hasNextLine()) break;
            String input = scanner.nextLine();
            if (input.equals("0")) break;
            handleInput(input, entity);
        }
    }

private void printMenuEntities() {
        System.out.println("Выберите сущность: ");
        System.out.println("1. Car");
        System.out.println("2. Student");
        System.out.println("3. Barrel");
        System.out.println("0. Выход");
        System.out.println();
        System.out.print("> ");
    }

    private void printCarMenu() {
        System.out.println("Меню: ");
        System.out.println("1. Импортировать из файла");
        System.out.println("2. Сгенерировать");
        System.out.println("3. Ввести вручную");
        System.out.println("4. Распечатать текущий список");
        System.out.println("5. Сортировать");
        System.out.println("6. Найти количество вхожднений элемента");
        System.out.println("7. Сортировать по чётным значениям");
        System.out.println("8. Сохранить текущий список в файл (добавить)");
        System.out.println("9. Очистить список");
        System.out.println("0. Назад");
        System.out.print("\n> ");
    }

    private void handleInput(String input, Entity entity) {
        switch (input) {
            case "1" -> {
                System.out.println("Введите имя файла: ");
                if (!scanner.hasNextLine()) break;
                String fileName = scanner.nextLine();
                ValidationResult result = model.importFromFile(fileName, entity);
                printValidationResult(result);
            }
            case "2" -> {
                System.out.print("Размер списка: ");
                int size = readInt();
                ValidationResult result = model.generate(size, entity);
                printValidationResult(result);
            }
            case "3" -> {
                String line;
                List<String> list = new ArrayList<>();
                while (true) {
                    System.out.println("Введите строку: ");
                    if (!scanner.hasNextLine()) break;
                    line = scanner.nextLine();
                    if (line.isBlank()) break;
                    list.add(line);
                }
                ValidationResult result = model.importFromLines(list, entity);
                printValidationResult(result);
                }
            case "4" -> {
                List<String> list = model.getItems(entity);
                for (String obj : list) {
                    System.out.println(obj);
                }
            }
            case "5" -> {
                model.sort(entity);
            }
            case "6" -> {
                System.out.println("Введите строку для поиска: ");
                if (!scanner.hasNextLine()) break;
                String line = scanner.nextLine();
                long result = model.getCount(line, entity);
                if (result == -1) {
                    break;
                }
                System.out.println("Встречается " + result + " раз");
            }
            case "7" -> {
                model.sortEven(entity);
            }
            case "8" -> {
                ValidationResult result = model.exportToFile(model.getItems(entity), entity);
                printValidationResult(result);
            }
            case "9" -> {
                model.clear(entity);
            }
        }
    }

    private void printValidationResult(ValidationResult result) {
        if (result.hasErrors()) {
            System.out.println("Ошибки: ");
            for(String error : result.getErrors()) {
                System.out.println(error + "; ");
            }
        }
    }

    private int readInt() {
        while (true) {
            System.out.println("Размер списка: ");
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошбика: " + line + " - не целое число. Попробуйте снова.");
            }
        }
    }
}
