package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.HealthCardIDException;

import static org.junit.jupiter.api.Assertions.*;

class HealthCardIDTest {

    private HealthCardID card;

    @BeforeEach
    void setUp() throws HealthCardIDException {
        card = new HealthCardID("1234567890123456");
    }

    @Test
    void shouldThrowExceptionWhenCodeIsNull() {
        assertThrows(HealthCardIDException.class, () -> new HealthCardID(null));
    }

    @Test
    void shouldThrowExceptionWhenCodeHasInvalidLength() {
        assertThrows(HealthCardIDException.class,
                () -> new HealthCardID("123456789"));
    }
}
