import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class BruteForceService {
    public static void bruteForceFile(String filePath) throws IOException {

        String content = FileUtils.readFile(filePath);
        int alphabetSize = FileUtils.getAlphabetSize();

        System.out.println("Запуск Brute Force...");
        System.out.println("Всего вариантов: " + alphabetSize);

        String resultDir = FileUtils.getResultDirectory(filePath);
        String bruteForceDir = resultDir + File.separator + "bruteForce" + File.separator;

        Files.createDirectories(Paths.get(bruteForceDir));

        for (int key = 0; key < alphabetSize; key++) {
            String decrypted = CesarCipher.decrypt(content, key);
            String outputPath = bruteForceDir + "key_" + key + ".txt";
            FileUtils.writeFile(outputPath, decrypted);

            if ((key + 1) % 5 == 0) {
                System.out.println("Обработано: " + (key + 1) + "/" + alphabetSize);
            }
        }

        System.out.println("Brute Force завершен! Все варианты сохранены в: " + bruteForceDir);
    }
}