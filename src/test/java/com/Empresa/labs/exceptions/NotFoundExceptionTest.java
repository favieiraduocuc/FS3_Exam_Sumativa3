package com.Empresa.labs.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotFoundExceptionTest {

    @Test
    void shouldStoreMessage() {
        NotFoundException ex = new NotFoundException("no existe");
        assertEquals("no existe", ex.getMessage());
    }
}
