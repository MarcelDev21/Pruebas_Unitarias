package tech.Marcel.data;

import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.DigitalEmptySignatureException;
import tech.Marcel.exceptions.DigitalSignatureException;

import static org.junit.jupiter.api.Assertions.*;

class DigitalSignatureTest {

    @Test
    void shouldThrowExceptionWhenSignatureIsNull() {
        assertThrows(DigitalSignatureException.class, () -> new DigitalSignature(null));
    }

    /*@Test
    void shouldThrowExceptionWhenSignatureIsEmpty() {
        assertThrows(DigitalEmptySignatureException.class, () -> new DigitalSignature(new byte[0]));
    }*/
}
