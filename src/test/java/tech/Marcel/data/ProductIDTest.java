package tech.Marcel.data;

import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.ProductIDContainException;
import tech.Marcel.exceptions.ProductIDException;

import static org.junit.jupiter.api.Assertions.*;

class ProductIDTest {

    @Test
    void shouldThrowExceptionWhenCodeIsNull() {
        assertThrows(ProductIDException.class, () -> new ProductID(null));
    }

    /*@Test
    void shouldThrowExceptionWhenCodeHasInvalidLength() {
        assertThrows(ProductIDContainException.class, () -> new ProductID(
                "123456789"));
    }

    @Test
    void shouldThrowExceptionWhenCodeIsNotNumeric() {
        assertThrows(ProductIDContainException.class, () -> new ProductID(
                "12345678901A"));
    }*/
}
