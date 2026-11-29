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
            printMenu();
            String input = scanner.nextLine();

            if (input.equals("1")) {
                startCarMenu();
            }
            if (input.equals("0")) {
                break;
            }
        }
    }

    private void startCarMenu() {
        while (true) {
            printCarMenu();
            String input = scanner.nextLine();

            if (input.equals("0")) break;

            handleCarInput(input);
        }
    }

    private void printMenu() {
        System.out.println("Выберите сущность: ");
        System.out.println("1. Car");
        System.out.println("0. Выход");
        System.out.println();
        System.out.print("> ");
    }

    private void printCarMenu() {
        System.out.println("Настройки Car: ");
        System.out.println("1. Импортировать из файла");
        System.out.println("2. Сгенерировать");
        System.out.println("3. Ввести вручную");
        System.out.println("4. Распечатать текущий список");
        System.out.println("0. Назад");
        System.out.print("\n> ");
    }

    private void handleCarInput(String input) {
        if (input.equals("1")) {
            System.out.println("Введите имя файла: ");
            String fileName = scanner.nextLine();
            ValidationResult result = model.importFromFile(fileName, Entity.CAR);
            printValidationResult(result);
        }
        if (input.equals("2")) {
            int size = askForSize();
            ValidationResult result = model.generate(size, Entity.CAR);
            printValidationResult(result);
        }
        if (input.equals("3")) {
            String line;
            List<String> list = new ArrayList<>();
            while (true) {
                System.out.println("Введите строку (0 - Выход): ");
                line = scanner.nextLine();
                if ("0".equals(line)) break;
                list.add(line);
            }
            ValidationResult result = model.importFromLines(list, Entity.CAR);
            printValidationResult(result);
        }
        if (input.equals("4")) {
            List<String> cars = model.getItems(Entity.CAR);
            for (String car : cars) {
                System.out.println(car);
            }
        }
    }

    private int askForSize() {
        System.out.print("Размер списка: ");
        return Integer.parseInt(scanner.nextLine());
    }

    private void printValidationResult(ValidationResult result) {
        if (result.hasErrors()) {
            System.out.println("Ошибки: ");
            for(String error : result.getErrors()) {
                System.out.println(error + "; ");
            }
        }
    }
}
