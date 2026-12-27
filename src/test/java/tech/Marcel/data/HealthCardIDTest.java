package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.AlphaNumerucExceptions;
import tech.Marcel.exceptions.CipWithCaratereExceptions;
import tech.Marcel.exceptions.HealthCardIDException;

import static org.junit.jupiter.api.Assertions.*;

class HealthCardIDTest {

    @Test
    void shouldThrowExceptionWhenCodeIsNull() {
        assertThrows(HealthCardIDException.class, () -> new HealthCardID(null));
    }

    @Test
    void shouldThrowExceptionWhenCodeHasInvalidLength() {
        assertThrows( CipWithCaratereExceptions.class,
                () -> new HealthCardID("123456789"));
    }

    /*@Test
    void TestAlphaNumerucExceptions (){
        assertThrows(AlphaNumerucExceptions.class,() -> new HealthCardID("123456789ABCDE!@"));
    }*/
}
