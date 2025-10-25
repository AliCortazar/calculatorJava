package org.example.calculator;

import java.io.*;

public class HistoryManager {
    private static final String HISTORY_FILE = "history.txt";

    public void saveOperation(String operation, double result) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(HISTORY_FILE, true))) {
            writer.println(operation + " = " + result);
        } catch (IOException e) {
            System.out.println("Ошибка сохранения истории: " + e.getMessage());
        }
    }

    public void showHistory() {
        try (BufferedReader reader = new BufferedReader(new FileReader(HISTORY_FILE))) {
            String line;
            System.out.println("История операций:");
            int counter = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println(counter + ". " + line);
                counter++;
            }
        } catch (IOException e) {
            System.out.println("История пуста или файл не найден");
        }
    }

    public void clearHistory() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(HISTORY_FILE))) {
            writer.print("");
            System.out.println("История очищена");
        } catch (IOException e) {
            System.out.println("Ошибка очистки истории: " + e.getMessage());
        }
    }
}
