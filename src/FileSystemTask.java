import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.stream.Stream;

public class FileSystemTask {

    public static void run() throws IOException {
        String surname = "Zaitsev";
        String name = "Semen";

        // 1. Создаём директорию <surname>
        Path rootDir = Paths.get(surname);
        Files.createDirectories(rootDir);

        // 2. Внутри создаём файл <name>
        Path nameFile = rootDir.resolve(name);
        if (!Files.exists(nameFile)) {
            Files.createFile(nameFile);
        }

        // 3. Создаём вложенные директории dir1/dir2/dir3 и копируем туда файл <name>
        Path dir1 = rootDir.resolve("dir1");
        Path dir2 = dir1.resolve("dir2");
        Path dir3 = dir2.resolve("dir3");
        Files.createDirectories(dir3);

        Files.copy(nameFile, dir3.resolve(name), StandardCopyOption.REPLACE_EXISTING);

        // 4. Внутри директории dir1 создаём файл file1
        Path file1 = dir1.resolve("file1");
        if (!Files.exists(file1)) {
            Files.createFile(file1);
        }

        // 5. Внутри директории dir2 создаём файл file2
        Path file2 = dir2.resolve("file2");
        if (!Files.exists(file2)) {
            Files.createFile(file2);
        }

        // 6. Рекурсивный обход директории <surname> с пометками D: и F:
        System.out.println("Содержимое директории " + surname + ":");
        try (Stream<Path> paths = Files.walk(rootDir)) {
            paths.forEach(path -> {
                if (Files.isDirectory(path)) {
                    System.out.println("D: " + path.getFileName());
                } else {
                    System.out.println("F: " + path.getFileName());
                }
            });
        }

        // 7. Удаляем директорию dir1 со всем её содержимым
        try (Stream<Path> pathsToDelete = Files.walk(dir1)) {
            pathsToDelete
                    .sorted(Comparator.reverseOrder())
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        } catch (IOException e) {
                            System.err.println("Не удалось удалить: " + path + " (" + e.getMessage() + ")");
                        }
                    });
        }

        System.out.println("\nДиректория dir1 успешно удалена.");
    }
}
