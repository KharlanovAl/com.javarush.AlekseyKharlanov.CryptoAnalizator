import java.io.File;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DecryptionService {
    public static void decryptionService(String filePath, Scanner scanner) throws IOException {
        System.out.print("Введите ключ дешифрования (число): ");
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
        String decrypted = CesarCipher.decrypt(content, key);

        String resultDir = FileUtils.getResultDirectory(filePath);
        String outputPath = resultDir + File.separator + "decryptFile.txt";

        FileUtils.writeFile(outputPath, decrypted);
        System.out.println("Файл расшифрован: " + outputPath);
    }
}