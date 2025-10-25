package org.example.calculator;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        HistoryManager history = new HistoryManager();

        System.out.println("Калькулятор запущен. Доступные команды:");
        System.out.println("- Введите выражение (например: 2 + 3)");
        System.out.println("- 'history' - показать историю");
        System.out.println("- 'clear' - очистить историю");
        System.out.println("- 'exit' - выйти");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if ("exit".equalsIgnoreCase(input)) {
                break;
            }

            if ("history".equalsIgnoreCase(input)) {
                history.showHistory();
                continue;
            }

            if ("clear".equalsIgnoreCase(input)) {
                history.clearHistory();
                continue;
            }

            try {
                String[] parts = input.split(" ");
                if (parts.length != 3) {
                    System.out.println("Неверный формат. Используйте: число оператор число");
                    continue;
                }

                double a = Double.parseDouble(parts[0]);
                String operator = parts[1];
                double b = Double.parseDouble(parts[2]);

                double result = calculate(calculator, a, operator, b);
                System.out.println("Результат: " + result);

                // Сохраняем в историю
                String operation = a + " " + operator + " " + b;
                history.saveOperation(operation, result);

            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        System.out.println("Работа калькулятора завершена.");
        scanner.close();
    }

    private static double calculate(Calculator calculator, double a, String operator, double b) {
        switch (operator) {
            case "+":
                return calculator.add(a, b);
            case "-":
                return calculator.subtract(a, b);
            case "*":
                return calculator.multiply(a, b);
            case "/":
                // Проверка деления на ноль
                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль!");
                }
                return calculator.divide(a, b);
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + operator);
        }
    }
}

