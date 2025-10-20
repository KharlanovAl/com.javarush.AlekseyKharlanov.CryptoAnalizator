import java.io.File;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class EncryptionService {

    public static void encryptionFile(String filePath, Scanner scanner) throws IOException {
        System.out.print("Введите ключ шифрования (число): ");
        int key;
        try {
            key = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: ключ должен быть числом!");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        String content = FileUtils.readFile(filePath);
        String encrypted = CesarCipher.encrypt(content, key);

        String resultDir = FileUtils.getResultDirectory(filePath);
        String outputPath = resultDir + File.separator + "encryptFile.txt";

        FileUtils.writeFile(outputPath, encrypted);
        System.out.println("Файл зашифрован: " + outputPath);
    }
}