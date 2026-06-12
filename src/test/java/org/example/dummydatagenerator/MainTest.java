package org.example.dummydatagenerator;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void parseCount_null이면_기본값() {
        assertEquals(10, Main.parseCount(null));
    }

    @Test
    void parseCount_빈_배열이면_기본값() {
        assertEquals(10, Main.parseCount(new String[]{}));
    }

    @Test
    void parseCount_정상_파싱() {
        assertEquals(5, Main.parseCount(new String[]{"--count", "5"}));
    }

    @Test
    void parseCount_옵션_없으면_기본값() {
        assertEquals(10, Main.parseCount(new String[]{"--file", "x.json"}));
    }

    @Test
    void parseCount_count가_마지막_인자이면_기본값() {
        assertEquals(10, Main.parseCount(new String[]{"--count"}));
    }

    @Test
    void parseCount_숫자_아니면_기본값() {
        assertEquals(10, Main.parseCount(new String[]{"--count", "abc"}));
    }

    @Test
    void parseCount_0이하이면_기본값() {
        assertEquals(10, Main.parseCount(new String[]{"--count", "0"}));
    }

    @Test
    void parseFilePath_null이면_기본값() {
        assertEquals(Path.of("orders.json"), Main.parseFilePath(null));
    }

    @Test
    void parseFilePath_빈_배열이면_기본값() {
        assertEquals(Path.of("orders.json"), Main.parseFilePath(new String[]{}));
    }

    @Test
    void parseFilePath_정상_파싱() {
        assertEquals(Path.of("data/x.json"), Main.parseFilePath(new String[]{"--file", "data/x.json"}));
    }

    @Test
    void parseFilePath_file이_마지막이면_기본값() {
        assertEquals(Path.of("orders.json"), Main.parseFilePath(new String[]{"--file"}));
    }

    @Test
    void parseSeed_null이면_null() {
        assertNull(Main.parseSeed(null));
    }

    @Test
    void parseSeed_빈_배열이면_null() {
        assertNull(Main.parseSeed(new String[]{}));
    }

    @Test
    void parseSeed_정상_파싱() {
        assertEquals(42L, Main.parseSeed(new String[]{"--seed", "42"}));
    }

    @Test
    void parseSeed_옵션_없으면_null() {
        assertNull(Main.parseSeed(new String[]{"--file", "x.json"}));
    }

    @Test
    void parseSeed_seed가_마지막이면_null() {
        assertNull(Main.parseSeed(new String[]{"--seed"}));
    }

    @Test
    void parseSeed_숫자_아니면_null() {
        assertNull(Main.parseSeed(new String[]{"--seed", "abc"}));
    }
}
