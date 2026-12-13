package practice31.task1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class ProcessorCatalog {
    private static Processor readProcessor(Scanner in, int key) {
        String[] prompts = {"Название процессора", "Тактовая частота (ГГц)", "Кеш (Кб)",
                "Частота шины (ГГц)", "SPECint", "SPECfp"};
        StringBuilder line = new StringBuilder(Integer.toString(key));
        for (String prompt : prompts) {
            System.out.print(prompt + ": ");
            line.append(", ").append(in.nextLine().trim());
        }
        return Processor.parse(line.toString());
    }

    public static void main(String[] args) throws IOException {
        int variant = args.length == 0 ? 1 : Integer.parseInt(args[0]);
        if (variant < 1 || variant > 6) throw new IllegalArgumentException("Вариант от 1 до 6");
        Path file = Path.of("PROCS.TXT");
        ProcessorTree tree = new ProcessorTree();
        for (String line : Files.readAllLines(file)) {
            if (!line.isBlank()) tree.add(Processor.parse(line));
        }
        Scanner in = new Scanner(System.in);
        System.out.println("L — дерево, A n — добавить, D n — удалить, S — сохранить, E — выйти");
        while (in.hasNextLine()) {
            String[] parts = in.nextLine().trim().split("\\s+");
            String command = parts[0].toUpperCase(java.util.Locale.ROOT);
            try {
                switch (command) {
                    case "L" -> tree.print(variant);
                    case "S" -> Files.write(file, tree.fileLines());
                    case "E" -> { return; }
                    case "A", "D" -> {
                        if (parts.length != 2) throw new IllegalArgumentException("Укажите ключ.");
                        int key = Integer.parseInt(parts[1]);
                        if (command.equals("D")) {
                            if (!tree.remove(key)) System.out.println("Запись не найдена.");
                        } else if (tree.contains(key)) System.out.println("Ключ уже существует.");
                        else tree.add(readProcessor(in, key));
                    }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}
