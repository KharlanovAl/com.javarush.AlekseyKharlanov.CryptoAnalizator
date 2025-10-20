import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class FileUtils {
    private static final String ALPHABET = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя .,-![ ]?:\"\"";
    private static final int ALPHABET_SIZE = ALPHABET.length();

    public static String getAlphabet() {
        return ALPHABET;
    }

    public static int getAlphabetSize() {
        return ALPHABET_SIZE;
    }

    // ДОБАВЛЕНО: Очистка пути от кавычек
    public static String cleanFilePath(String filePath) {
        filePath = filePath.replaceAll("^[\"']|[\"']$", "");

        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            filePath = filePath.replace("/", "\\");
        }

        return filePath.trim();
    }

    //создание папки для результата
    public static String getResultDirectory(String filePath) throws IOException {
        Path originalPath = Paths.get(filePath);
        Path parentDir = originalPath.getParent();

        if (parentDir == null) {
            parentDir = Paths.get(".");
        }

        String resultDir = parentDir + File.separator + "CryptoResults";
        Files.createDirectories(Paths.get(resultDir));
        return resultDir;
    }

    // чтение файла и исключения
    public static String readFile(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("Файл не найден: " + filePath);
        }
        if (!file.canRead()) {
            throw new IOException("Нет прав на чтение файла: " + filePath);
        }
        if (!filePath.toLowerCase().endsWith(".txt")) {
            System.out.println("Предупреждение: файл не .txt расширения");
        }
        return new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);
    }

    public static void writeFile(String filePath, String content) throws IOException {
        Path path = Paths.get(filePath);
        Files.createDirectories(path.getParent());
        Files.write(path, content.getBytes(StandardCharsets.UTF_8));
    }
}