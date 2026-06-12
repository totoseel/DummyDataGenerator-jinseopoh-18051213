package org.example.dummydatagenerator;

import org.example.dummydatagenerator.generator.RandomOrderGenerator;
import org.example.dummydatagenerator.model.Order;
import org.example.dummydatagenerator.view.ConsoleGeneratorView;
import org.example.dummydatagenerator.writer.JsonFileDataWriter;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        int count = parseCount(args);
        Path filePath = parseFilePath(args);
        Long seed = parseSeed(args);

        ConsoleGeneratorView view = new ConsoleGeneratorView(System.out);
        JsonFileDataWriter writer = new JsonFileDataWriter(filePath);
        RandomOrderGenerator generator = seed != null
                ? new RandomOrderGenerator(seed)
                : new RandomOrderGenerator();

        view.showMessage("생성 건수: " + count + ", 파일: " + filePath.toAbsolutePath());

        List<Order> generated = generator.generate(count, writer.loadExistingIds());
        writer.write(generated);
        view.showResult(generated);
        view.showMessage("저장 완료: " + filePath.toAbsolutePath());
    }

    static int parseCount(String[] args) {
        if (args == null) return 10;
        for (int i = 0; i < args.length - 1; i++) {
            if ("--count".equals(args[i])) {
                try {
                    int v = Integer.parseInt(args[i + 1]);
                    return v > 0 ? v : 10;
                } catch (NumberFormatException e) {
                    return 10;
                }
            }
        }
        return 10;
    }

    static Path parseFilePath(String[] args) {
        if (args == null) return Paths.get("orders.json");
        for (int i = 0; i < args.length - 1; i++) {
            if ("--file".equals(args[i])) {
                return Paths.get(args[i + 1]);
            }
        }
        return Paths.get("orders.json");
    }

    static Long parseSeed(String[] args) {
        if (args == null) return null;
        for (int i = 0; i < args.length - 1; i++) {
            if ("--seed".equals(args[i])) {
                try {
                    return Long.parseLong(args[i + 1]);
                } catch (NumberFormatException e) {
                    return null;
                }
            }
        }
        return null;
    }
}
