package org.example;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringUtilDemoTest {
    @Test
    void testIsEmptyWithNull() {
        assertTrue(StringUtilDemo.isEmpty(null));
    }

    @Test
    void testIsEmptyWithEmptyString() {
        assertTrue(StringUtilDemo.isEmpty(""));
    }

    @Test
    void testIsEmptyWithNonEmptyString() {
        assertFalse(StringUtilDemo.isEmpty("hello"));
    }
}