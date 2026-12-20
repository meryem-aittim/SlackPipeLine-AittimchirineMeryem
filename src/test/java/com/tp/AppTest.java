package com.tp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void testAddition() {
        assertEquals(5, new App().addition(2, 3));
    }
}
