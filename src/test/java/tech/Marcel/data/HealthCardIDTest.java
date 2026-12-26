package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HealthCardIDTest {

    private HealthCardID card;

    @BeforeEach
    void setUp() {
        card = new HealthCardID("ABC123");
    }

    @Test
    void getPersonalIDReturnsCode() {
        assertEquals("ABC123", card.getPersonalID());
    }
}
