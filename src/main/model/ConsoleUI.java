package main.model;

import main.model.objects.Car;
import main.model.Model;
import main.model.controllers.CarModelController;
import main.model.results.ValidationResult;

import java.util.Scanner;;

public class ConsoleUI {
    public static void main(String[] args) {
        ModelController<Car> model = new CarModelController(); // пока только для Car
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Добавить выдор сущности? (barrel, car, student)

        while (running) {
            System.out.println("МЕНЮ:");
            System.out.println("1. Загрузить из файла");
            System.out.println("2. Ввести вручную");
            System.out.println("3. Сгенерировать случайно");
            System.out.println("4. Вывести текущий список");
            System.out.println("5. Сортировать");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine();

            switch(choice) {
                case "1":

                case "2":
                     System.out.println("Вводите строки (пустая строка - закончить):");
                    while (true) {
                        String line = scanner.nextLine();
                        if (line.isBlank()) break;
                        ValidationResult r2 = model.addLine(line);
                        printErrors(r2);
                    }
                    break;
                case "3":

                case "4":

                case "5":

                case "0":
                    
            };
        }
        scanner.close();
    }

     // Метод для вывода ошибок валидации
    private static void printErrors(ValidationResult result) {
        if (result.hasErrors()) {
            System.out.println("Ошибки:");
            for (String error : result.getErrors()) {
                System.out.println(" - " + error);
            }
        } else {
            System.out.println("Успешно!");
        }
    }
}
