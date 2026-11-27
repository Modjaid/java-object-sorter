package main.model;

import main.model.controllers.ModelController;
import main.model.controllers.CarModelController;
import main.model.controllers.StudentModelController;
import main.model.controllers.BarrelModelController;
import main.model.results.ValidationResult;

import java.util.List;
import java.util.Scanner;;

public class ConsoleUI {
    private static ModelController<?> currentController = null;
    private static String currentEntityName = "";
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            if (currentController == null) 
            {
                System.out.println("\n ВЫБЕРИТЕ СУЩНОСТЬ");
                System.out.println("1. Автомобиль");
                System.out.println("2. Студент");
                System.out.println("3. Бочка");
                System.out.println("0. Выход");
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1" -> {
                        currentController = new CarModelController();
                        currentEntityName = "Автомобиль";
                        System.out.print("Выбрана сущность: " + currentEntityName);
                    }
                    case "2" -> { 
                        currentController = new StudentModelController(); // в разработке!
                        currentEntityName = "Студент";
                        System.out.print("Выбрана сущность: " + currentEntityName);
                    }
                    case "3" -> {
                        currentController = new BarrelModelController(); // в разработке!
                        currentEntityName = "Бочка";
                        System.out.print("Выбрана сущность: " + currentEntityName);
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Некорректный ввод!");
                    
                }
            } else {
                System.out.println("\n МЕНЮ");
                System.out.println("1. Загрузить из файла");
                System.out.println("2. Ввести вручную");
                System.out.println("3. Сгенерировать случайно");
                System.out.println("4. Сортировать");
                System.out.println("5. Вывести текущий список");
                System.out.println("0. Выход");
                String choice = scanner.nextLine();

                switch(choice) {
                    case "1" -> {
                        System.out.println("Введите путь к файлу: ");
                        String path = scanner.nextLine();
                        ValidationResult result = currentController.importFromFile(path);
                        printValidationResult(result);
                    }
                    case "2" -> {
                        System.out.println("Вводите строки: ");
                        while (true) {
                            String line = scanner.nextLine();
                            if (line.isBlank()) break;
                            ValidationResult result = currentController.addLine(line);
                            printValidationResult(result);
                        }
                    }
                    case "3" -> {
                        System.out.println("Введите размер списка: ");
                        try {
                            int size = Integer.parseInt(scanner.nextLine());
                            ValidationResult result = currentController.generateRandom(size);
                            printValidationResult(result);
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: введите целое число");
                        }
                    }
                    case "4" -> {
                        System.out.println("Отсортированный список: ");
                        // TODO
                    }
                    case "5" -> {
                        List<?> list = currentController.getObjects();
                        if(list.isEmpty()) {
                            System.out.println("В списке ничего нет.");
                            return;
                        }
                        System.out.println("Список: ");
                        for (Object obj : list) {
                            System.out.println(obj);
                        }
                    }
                    case "0" -> {
                        currentController = null;
                        currentEntityName = "";
                    }
                    default -> System.out.println("Некорректный ввод!");
                        
                };
            }
        }
        scanner.close();
    }

    private static void printValidationResult(ValidationResult result) {
        if (result.hasErrors()) {
            System.out.println("Ошибки:");
            for (String error : result.getErrors()) {
                System.out.println(" | " + error);
            }
        } else {
            System.out.println("Успешно!");
        }
    }
}
