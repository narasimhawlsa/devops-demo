package com.example.devops;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void greetReturnsExpectedMessage() {
        assertEquals("Hello, DevOps! Built with Maven.", App.greet("DevOps"));
    }
}
