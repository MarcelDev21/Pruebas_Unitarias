package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.*;
import tech.Marcel.medicalconsultation.MedicalPrescription;

import static org.junit.jupiter.api.Assertions.*;

public class MedicalPrescriptionTest {

    private HealthCardID cip;
    private ProductID productID;
    private String[] instruct;
    private MedicalPrescription prescription;

    @BeforeEach
    void setUp() throws Exception {
        cip = new HealthCardID("1234567890ABCDEF");
        productID = new ProductID("123456789012");
        instruct = new String[]{"BEFORELUNCH", "15", "2", "3", "DAY", "Tomar con agua"};
        prescription = new MedicalPrescription(cip, 123, "Diabetes");
    }


    @Test
    void shouldInitializeCipCorrectly() {
        assertEquals(cip, prescription.getCip());
    }

    @Test
    void shouldInitializeIllnessCorrectly() {
        assertEquals("Diabetes", prescription.getIllness());
    }

    @Test
    void shouldThrowExceptionWhenCipIsNull() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalPrescription(null, 123, "Diabetes"));
    }

    @Test
    void shouldAddLineCorrectly() throws Exception {
        prescription.addLine(productID, instruct, 1);
        assertEquals(1, prescription.getLine().size());
        assertEquals(productID, prescription.getLine().get(0).getProductID());
        assertEquals(1, prescription.getLine().get(0).getQuantity());
    }

    @Test
    void shouldThrowExceptionWhenProductIsAlreadyInPrescription() throws Exception {
        prescription.addLine(productID, instruct, 1);
        ProductID sameProduct = new ProductID("123456789012");
        assertThrows(ProductAlreadyInPrescriptionException.class, () -> prescription.addLine(sameProduct, instruct, 1));
    }

    @Test
    void shouldThrowExceptionWhenInstructIsIncomplete() {
        String[] incomplete = {"BEFORELUNCH", "15"};
        assertThrows(IncorrectTakingGuidelinesException.class, () -> prescription.addLine(productID, incomplete, 1));
    }

    @Test
    void shouldThrowExceptionWhenQuantityIsNotPositive() {
        assertThrows(IncorrectParametersException.class, () -> prescription.addLine(productID, instruct, 0));
    }

    // MODIFY DOSE TESTS
    @Test
    void shouldModifyDoseCorrectly() throws Exception {
        float newDose = 5.0f;
        prescription.addLine(productID, instruct, 1);
        prescription.modifyDoseInLine(productID, newDose);
        assertEquals(newDose, prescription.getLine().get(0).getGuideline().getPosology().getDose());
    }

    @Test
    void shouldThrowExceptionWhenNewDoseIsNotPositive() throws Exception {
        prescription.addLine(productID, instruct, 1);
        assertThrows(DoseMustBePositiveException.class, () -> prescription.modifyDoseInLine(productID, 0));
    }

    @Test
    void shouldThrowExceptionWhenModifyingProductNotInPrescription() {
        assertThrows(ProductNotInPrescriptionException.class, () -> prescription.modifyDoseInLine(productID, 5.0f));
    }

    // REMOVE LINE TESTS
    @Test
    void shouldRemoveLineCorrectly() throws Exception {
        prescription.addLine(productID, instruct, 1);
        prescription.removeLine(productID);
        assertTrue(prescription.getLine().isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenRemovingProductNotInPrescription() {
        assertThrows(ProductNotInPrescriptionException.class, () -> prescription.removeLine(productID));
    }

    @Test
    void shouldThrowExceptionWhenDoseIsNegative() {
        instruct[2] = "-2";
        assertThrows(IncorrectTakingGuidelinesException.class, () -> prescription.addLine(productID, instruct, 1));
    }
}
