package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.IncorrectParametersException;
import tech.Marcel.medicalconsultation.MedicalHistory;

import static org.junit.jupiter.api.Assertions.*;

public class MedicalHistoryTest {

    private HealthCardID cip;
    private MedicalHistory medicalHistory;

    @BeforeEach
    void setUp() throws Exception {
        cip = new HealthCardID("1234567890ABCDEF");
        medicalHistory = new MedicalHistory(cip, 123);
    }

    // CONSTRUCTOR AND GETTER TESTS
    @Test
    void shouldInitializeCipCorrectly() {
        assertEquals(cip, medicalHistory.getCip());
    }

    @Test
    void shouldInitializeMembShipNumbCorrectly() {
        assertEquals(123, medicalHistory.getMembShipNumb());
    }

    @Test
    void shouldInitializeHistoryEmpty() {
        assertEquals("", medicalHistory.getHistory());
    }

    @Test
    void shouldThrowExceptionWhenCipIsNull() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalHistory(null, 123));
    }

    @Test
    void shouldThrowExceptionWhenMembShipNumbIsZero() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalHistory(cip, 0));
    }

    @Test
    void shouldThrowExceptionWhenMembShipNumbIsNegative() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalHistory(cip, -1));
    }

    // ADD ANNOTATIONS TESTS
    @Test
    void shouldAddAnnotationCorrectly() throws IncorrectParametersException {
        medicalHistory.addMedicalHistoryAnnotations("Dolor de cabeza");
        assertEquals("Dolor de cabeza", medicalHistory.getHistory());
    }

    @Test
    void shouldAddSeveralAnnotationsCorrectly() throws IncorrectParametersException {
        medicalHistory.addMedicalHistoryAnnotations("Dolor de cabeza");
        medicalHistory.addMedicalHistoryAnnotations("Fiebre");
        assertEquals("Dolor de cabeza\nFiebre", medicalHistory.getHistory());
    }

    @Test
    void shouldThrowExceptionWhenAnnotationIsBlank() {
        assertThrows(IncorrectParametersException.class, () -> medicalHistory.addMedicalHistoryAnnotations("   "));
    }

    // SET NEW DOCTOR TESTS
    @Test
    void shouldModifyDoctorCorrectly() throws IncorrectParametersException {
        int newDoctor = 456;
        medicalHistory.setNewDoctor(newDoctor);
        assertEquals(newDoctor, medicalHistory.getMembShipNumb());
    }

    @Test
    void shouldThrowExceptionWhenNewDoctorIsNotPositive() {
        assertThrows(IncorrectParametersException.class, () -> medicalHistory.setNewDoctor(0));
    }

    @Test
    void shouldThrowExceptionWhenAnnotationIsNull() {
        assertThrows(IncorrectParametersException.class, () -> medicalHistory.addMedicalHistoryAnnotations(null));
    }
}
