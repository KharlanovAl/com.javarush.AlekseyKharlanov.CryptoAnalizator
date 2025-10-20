import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class CryptoApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //System.out.println("абвгдеёжзийклмнопрстуфхцчшщъыьэюя .,-![ ]?:\"\"");
        System.out.println("=== Криптографическое приложение ===");

        while (true) {
            System.out.println("\nВыберите режим:");
            System.out.println("1 - Шифрование");
            System.out.println("2 - Дешифровка");
            System.out.println("3 - Brute Force");
            System.out.println("4 - Выход");
            System.out.print("Ваш выбор: ");

            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число от 1 до 4");
                continue;
            }

            if (choice == 4) {
                System.out.println("Выход из программы...");
                break;
            }

            if (choice < 1 || choice > 4) {
                System.out.println("Неверный выбор! Введите число от 1 до 4");
                continue;
            }

            System.out.print("Введите путь к файлу: ");
            String filePath = scanner.nextLine().trim();
            filePath = FileUtils.cleanFilePath(filePath);

            try {
                switch (choice) {
                    case 1:
                        EncryptionService.encryptionFile(filePath, scanner);
                        break;
                    case 2:
                        DecryptionService.decryptionService(filePath, scanner);
                        break;
                    case 3:
                        BruteForceService.bruteForceFile(filePath);
                        break;
                }
            } catch (IOException e) {
                System.out.println("Ошибка работы с файлом: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
