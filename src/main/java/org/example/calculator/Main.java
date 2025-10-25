package org.example.calculator;


import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Calculator calculator = new Calculator();

            System.out.println("Калькулятор запущен. Введите 'exit' для выхода.");

            while (true) {
                System.out.print("Введите выражение (например: 2 + 3): ");
                String input = scanner.nextLine();

                if ("exit".equalsIgnoreCase(input)) {
                    break;
                }

                try {
                    String[] parts = input.split(" ");
                    double a = Double.parseDouble(parts[0]);
                    String operator = parts[1];
                    double b = Double.parseDouble(parts[2]);

                    double result = calculate(calculator, a, operator, b);
                    System.out.println("Результат: " + result);

                } catch (Exception e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }

            scanner.close();
        }

        private static double calculate(Calculator calculator, double a, String operator, double b) {
            switch (operator) {
                case "+": return calculator.add(a, b);
                case "-": return calculator.subtract(a, b);
                case "*": return calculator.multiply(a, b);
                case "/": return calculator.divide(a, b);
                default: throw new IllegalArgumentException("Неизвестная операция: " + operator);
            }
        }
    }

