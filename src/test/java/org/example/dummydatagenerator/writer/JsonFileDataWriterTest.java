package org.example.dummydatagenerator.writer;

import org.example.dummydatagenerator.model.Order;
import org.example.dummydatagenerator.model.OrderStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class JsonFileDataWriterTest {

    @TempDir
    Path tempDir;

    private final LocalDateTime NOW = LocalDateTime.of(2026, 6, 12, 9, 0, 0);

    private Order order(String id) {
        return new Order(id, "SMP-A1", OrderStatus.PENDING, 10, NOW);
    }

    @Test
    void 생성자에_null이면_예외() {
        assertThrows(IllegalArgumentException.class, () -> new JsonFileDataWriter(null));
    }

    @Test
    void getFilePath_반환값이_맞다() {
        Path p = tempDir.resolve("orders.json");
        assertEquals(p, new JsonFileDataWriter(p).getFilePath());
    }

    @Test
    void write에_null이면_예외() {
        JsonFileDataWriter writer = new JsonFileDataWriter(tempDir.resolve("orders.json"));
        assertThrows(IllegalArgumentException.class, () -> writer.write(null));
    }

    @Test
    void write_후_파일이_생성된다() {
        Path p = tempDir.resolve("orders.json");
        new JsonFileDataWriter(p).write(List.of(order("ORD-001")));
        assertTrue(Files.exists(p));
    }

    @Test
    void write_후_데이터가_읽힌다() throws IOException {
        Path p = tempDir.resolve("orders.json");
        JsonFileDataWriter writer = new JsonFileDataWriter(p);
        writer.write(List.of(order("ORD-001"), order("ORD-002")));

        String content = Files.readString(p);
        assertTrue(content.contains("ORD-001"));
        assertTrue(content.contains("ORD-002"));
    }

    @Test
    void write_두_번_호출시_병합된다() {
        Path p = tempDir.resolve("orders.json");
        JsonFileDataWriter writer = new JsonFileDataWriter(p);
        writer.write(List.of(order("ORD-001")));
        writer.write(List.of(order("ORD-002")));

        Set<String> ids = writer.loadExistingIds();
        assertTrue(ids.contains("ORD-001"));
        assertTrue(ids.contains("ORD-002"));
    }

    @Test
    void write_같은_orderId는_덮어쓴다() {
        Path p = tempDir.resolve("orders.json");
        JsonFileDataWriter writer = new JsonFileDataWriter(p);
        writer.write(List.of(order("ORD-001")));
        Order updated = new Order("ORD-001", "SMP-B2", OrderStatus.COMPLETED, 99, NOW);
        writer.write(List.of(updated));

        Set<String> ids = writer.loadExistingIds();
        assertEquals(1, ids.size());
    }

    @Test
    void loadExistingIds_파일_없으면_빈_set() {
        Path p = tempDir.resolve("orders.json");
        assertTrue(new JsonFileDataWriter(p).loadExistingIds().isEmpty());
    }

    @Test
    void write_빈_리스트도_허용된다() {
        Path p = tempDir.resolve("orders.json");
        JsonFileDataWriter writer = new JsonFileDataWriter(p);
        writer.write(List.of(order("ORD-001")));
        writer.write(Collections.emptyList());
        assertEquals(1, writer.loadExistingIds().size());
    }

    @Test
    void 손상된_파일이면_UncheckedIOException() throws IOException {
        Path p = tempDir.resolve("orders.json");
        Files.writeString(p, "{ broken }");
        assertThrows(java.io.UncheckedIOException.class,
                () -> new JsonFileDataWriter(p).write(List.of(order("ORD-001"))));
    }

    @Test
    void 부모_디렉토리가_없으면_UncheckedIOException() {
        Path bad = tempDir.resolve("no-such-dir").resolve("orders.json");
        assertThrows(java.io.UncheckedIOException.class,
                () -> new JsonFileDataWriter(bad).write(List.of(order("ORD-001"))));
    }

    @Test
    void 상대경로로도_저장된다() throws IOException {
        Path rel = Path.of("orders-test-" + System.nanoTime() + ".json");
        JsonFileDataWriter writer = new JsonFileDataWriter(rel);
        try {
            writer.write(List.of(order("ORD-REL")));
            assertTrue(writer.loadExistingIds().contains("ORD-REL"));
        } finally {
            Files.deleteIfExists(rel.toAbsolutePath());
        }
    }

    @Test
    void tryDelete_null이면_아무것도_하지_않는다() {
        assertDoesNotThrow(() -> JsonFileDataWriter.tryDelete(null));
    }

    @Test
    void tryDelete_존재하는_파일을_삭제한다() throws IOException {
        Path f = Files.createTempFile(tempDir, "try-del-", ".tmp");
        assertTrue(Files.exists(f));
        JsonFileDataWriter.tryDelete(f);
        assertFalse(Files.exists(f));
    }

    @Test
    void tryDelete_존재하지_않는_파일이면_IOException을_삼킨다() {
        Path ghost = tempDir.resolve("ghost.tmp");
        assertDoesNotThrow(() -> JsonFileDataWriter.tryDelete(ghost));
    }
}
