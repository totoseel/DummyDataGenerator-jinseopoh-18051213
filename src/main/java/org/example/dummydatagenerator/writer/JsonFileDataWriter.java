package org.example.dummydatagenerator.writer;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.dummydatagenerator.model.Order;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class JsonFileDataWriter implements DataWriter {

    private final Path filePath;
    private final ObjectMapper mapper;

    public JsonFileDataWriter(Path filePath) {
        if (filePath == null) throw new IllegalArgumentException("filePath는 null일 수 없습니다.");
        this.filePath = filePath;
        this.mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    public void write(List<Order> orders) {
        if (orders == null) throw new IllegalArgumentException("orders는 null일 수 없습니다.");

        Map<String, Order> merged = loadExisting();
        for (Order o : orders) {
            merged.put(o.getOrderId(), o);
        }
        persist(new ArrayList<>(merged.values()));
    }

    public Set<String> loadExistingIds() {
        return loadExisting().keySet();
    }

    private Map<String, Order> loadExisting() {
        if (!Files.exists(filePath)) return new LinkedHashMap<>();
        try {
            List<Order> list = mapper.readValue(filePath.toFile(), new TypeReference<List<Order>>() {});
            Map<String, Order> map = new LinkedHashMap<>();
            for (Order o : list) map.put(o.getOrderId(), o);
            return map;
        } catch (IOException e) {
            throw new UncheckedIOException("데이터 파일을 읽을 수 없습니다: " + filePath, e);
        }
    }

    private void persist(List<Order> orders) {
        Path tmp = null;
        try {
            Path parentDir = filePath.getParent() != null
                    ? filePath.getParent()
                    : filePath.toAbsolutePath().getParent();
            tmp = Files.createTempFile(parentDir, ".orders-", ".tmp");
            mapper.writerWithDefaultPrettyPrinter().writeValue(tmp.toFile(), orders);
            Files.move(tmp, filePath, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            tryDelete(tmp);
            throw new UncheckedIOException("데이터 파일을 저장할 수 없습니다: " + filePath, e);
        }
    }

    static void tryDelete(Path path) {
        if (path == null) return;
        try {
            Files.delete(path);
        } catch (IOException ignored) {}
    }

    public Path getFilePath() {
        return filePath;
    }
}
