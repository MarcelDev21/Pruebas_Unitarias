package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.exceptions.IncorrectParametersException;
import tech.Marcel.medicalconsultation.MedicalReport;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

public class MedicalReportTest {

    private HealthCardID cip;
    private MedicalReport medicalReport;

    @BeforeEach
    void setUp() throws Exception {
        cip = new HealthCardID("1234567890ABCDEF");
        medicalReport = new MedicalReport(cip, 123, "Diabetes");
    }

    // CONSTRUCTOR AND GETTER TESTS
    @Test
    void shouldInitializeCipCorrectly() {
        assertEquals(cip, medicalReport.getCip());
    }

    @Test
    void shouldInitializeMembShipNumbCorrectly() {
        assertEquals(123, medicalReport.getMembShipNumb());
    }

    @Test
    void shouldInitializeIllnessCorrectly() {
        assertEquals("Diabetes", medicalReport.getIllness());
    }

    @Test
    void shouldThrowExceptionWhenCipIsNull() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalReport(null, 123, "Diabetes"));
    }

    @Test
    void shouldThrowExceptionWhenMembShipNumbIsZero() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalReport(cip, 0, "Diabetes"));
    }

    @Test
    void shouldThrowExceptionWhenMembShipNumbIsNegative() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalReport(cip, -1, "Diabetes"));
    }

    @Test
    void shouldThrowExceptionWhenIllnessIsNull() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalReport(cip, 123, null));
    }

    @Test
    void shouldThrowExceptionWhenIllnessIsBlank() {
        assertThrows(IncorrectParametersException.class, () -> new MedicalReport(cip, 123, "   "));
    }

    // SETTER TESTS
    @Test
    void shouldModifyNameTechCorrectly() {
        String newNameTech = "Juan";
        medicalReport.setNameTech(newNameTech);
        assertEquals(newNameTech, medicalReport.getNameTech());
    }

    @Test
    void shouldModifyResultsAssesmCorrectly() {
        String newResults = "Resultados normales";
        medicalReport.setResultsAssesm(newResults);
        assertEquals(newResults, medicalReport.getResultsAssesm());
    }

    @Test
    void shouldModifyResultsGraphicCorrectly() {
        Graphics newGraphic = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB).createGraphics();
        medicalReport.setResultsGraphic(newGraphic);
        assertEquals(newGraphic, medicalReport.getResultsGraphic());
    }

    @Test
    void shouldModifyOtherObservCorrectly() {
        String newObserv = "Repetir la prueba";
        medicalReport.setOtherObserv(newObserv);
        assertEquals(newObserv, medicalReport.getOtherObserv());
    }
}
