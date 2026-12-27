package tech.Marcel.data;

import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.EPrescripCodeException;
import tech.Marcel.exceptions.EPrescripCodeFormatException;

import static org.junit.jupiter.api.Assertions.*;

class ePrescripCodeTest {

    @Test
    void shouldThrowExceptionWhenCodeIsNull() {
        assertThrows(EPrescripCodeException.class, () -> new ePrescripCode(null));
    }

    @Test
    void shouldThrowExceptionWhenCodeHasInvalidLength() {
        assertThrows(EPrescripCodeFormatException.class, () -> new ePrescripCode("ABC123"));
    }

    /*@Test
    void shouldThrowExceptionWhenCodeIsNotAlphanumeric() {
        assertThrows(EPrescripCodeFormatException.class, () -> new ePrescripCode("ABCDE1234!"));
    }*/
}
