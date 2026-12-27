package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.doubles.HealthNationalServiceStub;
import tech.Marcel.doubles.MedicalAppointmentsSchedulingSpy;
import tech.Marcel.doubles.MedicalReportServiceStub;
import tech.Marcel.exceptions.*;
import tech.Marcel.medicalconsultation.ConsultationTerminal;
import tech.Marcel.medicalconsultation.MedicalHistory;
import tech.Marcel.medicalconsultation.MedicalPrescription;
import tech.Marcel.medicalconsultation.MedicalReport;

import java.time.LocalTime;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class ConsultationTerminalTest {

    private static final long ONE_DAY = 24L * 60 * 60 * 1000;

    private HealthCardID cip;
    private ProductID productID;
    private String[] instruct;
    private Date tomorrow;
    private MedicalHistory history;
    private MedicalPrescription prescription;

    private HealthNationalServiceStub healthService;
    private MedicalReportServiceStub reportService;
    private MedicalAppointmentsSchedulingSpy scheduling;
    private ConsultationTerminal terminal;

    @BeforeEach
    void setUp() throws Exception {
        cip = new HealthCardID("1234567890ABCDEF");
        productID = new ProductID("123456789012");
        instruct = new String[]{"BEFORELUNCH", "15", "2", "3", "DAY", "Tomar con agua"};
        tomorrow = new Date(System.currentTimeMillis() + ONE_DAY);
        history = new MedicalHistory(cip, 123);
        prescription = new MedicalPrescription(cip, 123, "Diabetes");

        healthService = new HealthNationalServiceStub();
        healthService.history = history;
        healthService.prescription = prescription;
        healthService.sentPrescription = prescription;
        reportService = new MedicalReportServiceStub();
        scheduling = new MedicalAppointmentsSchedulingSpy();

        terminal = new ConsultationTerminal();
        terminal.setHealthNationalService(healthService);
        terminal.setMedicalReportService(reportService);
        terminal.setMedicalAppointmentsScheduling(scheduling);
        terminal.initRevision(cip, "Diabetes");
    }

    @Test
    void shouldGetLastDiagnTestCorrectly() throws Exception {
        reportService.report = new MedicalReport(cip, 123, "Diabetes");
        assertDoesNotThrow(() -> terminal.getLastDiagnTest());
    }

    @Test
    void shouldThrowExceptionWhenReportIsNull() {
        assertThrows(MedicalReportCorruptedException.class, () -> terminal.getLastDiagnTest());
    }

    @Test
    void shouldEnterDiagnTestAssessCorrectly() throws Exception {
        terminal.enterDiagnTestAssess("Resultados normales");
        assertEquals("Resultados normales", history.getHistory());
    }

    @Test
    void shouldEnterMedicalAssessInHistoryCorrectly() throws Exception {
        terminal.enterMedicalAssessInHistory("Paciente estable");
        assertEquals("Paciente estable", history.getHistory());
    }

    @Test
    void shouldEnterMedicineCorrectly() throws Exception {
        terminal.initMedicalPrescriptionEdition();
        terminal.enterMedicineWithGuidelines(productID, instruct, 1);
        assertEquals(1, prescription.getLine().size());
        assertEquals(productID, prescription.getLine().get(0).getProductID());
    }

    @Test
    void shouldThrowExceptionWhenMedicineIsAlreadyInPrescription() throws Exception {
        terminal.initMedicalPrescriptionEdition();
        terminal.enterMedicineWithGuidelines(productID, instruct, 1);
        assertThrows(ProductAlreadyInPrescriptionException.class,
                () -> terminal.enterMedicineWithGuidelines(productID, instruct, 1));
    }

    @Test
    void shouldModifyDoseCorrectly() throws Exception {
        float newDose = 5.0f;
        terminal.initMedicalPrescriptionEdition();
        terminal.enterMedicineWithGuidelines(productID, instruct, 1);
        terminal.modifyDoseInLine(productID, newDose);
        assertEquals(newDose, prescription.getLine().get(0).getGuideline().getPosology().getDose());
    }

    @Test
    void shouldThrowExceptionWhenModifyingProductNotInPrescription() {
        terminal.initMedicalPrescriptionEdition();
        assertThrows(ProductNotInPrescriptionException.class, () -> terminal.modifyDoseInLine(productID, 5.0f));
    }

    @Test
    void shouldRemoveLineCorrectly() throws Exception {
        terminal.initMedicalPrescriptionEdition();
        terminal.enterMedicineWithGuidelines(productID, instruct, 1);
        terminal.removeLine(productID);
        terminal.confirmDecision('y');
        assertTrue(prescription.getLine().isEmpty());
    }

    @Test
    void shouldNotRemoveLineWhenDecisionIsNo() throws Exception {
        terminal.initMedicalPrescriptionEdition();
        terminal.enterMedicineWithGuidelines(productID, instruct, 1);
        terminal.removeLine(productID);
        terminal.confirmDecision('n');
        assertEquals(1, prescription.getLine().size());
    }

    @Test
    void shouldStampSignatureCorrectly() throws Exception {
        terminal.setDigitalSignature(new DigitalSignature(new byte[]{1, 2, 3}));
        assertDoesNotThrow(() -> terminal.stampeeSignature());
    }

    @Test
    void shouldThrowExceptionWhenRemovingProductNotInPrescription() {
        terminal.initMedicalPrescriptionEdition();
        assertThrows(ProductNotInPrescriptionException.class, () -> terminal.removeLine(productID));
    }

    // ENDING DATE TESTS
    @Test
    void shouldEnterEndingDateCorrectly() {
        assertDoesNotThrow(() -> terminal.enterTreatmentEndingDate(tomorrow));
    }

    @Test
    void shouldThrowExceptionWhenEndingDateIsInThePast() {
        Date yesterday = new Date(System.currentTimeMillis() - ONE_DAY);
        assertThrows(IncorrectEndingDateException.class, () -> terminal.enterTreatmentEndingDate(yesterday));
    }

    @Test
    void shouldThrowExceptionWhenSignatureIsNotAvailable() {
        assertThrows(eSignatureException.class, () -> terminal.stampeeSignature());
    }

    @Test
    void shouldSendHistoryAndPrescriptionCorrectly() throws Exception {
        MedicalPrescription registered = new MedicalPrescription(cip, 123, "Diabetes");
        healthService.sentPrescription = registered;
        assertSame(registered, terminal.sendHistoryAndPrescription());
    }

    @Test
    void shouldThrowExceptionWhenSentPrescriptionIsNull() {
        healthService.sentPrescription = null;
        assertThrows(IncorrectMedicalPrescriptionException.class, () -> terminal.sendHistoryAndPrescription());
    }

    @Test
    void shouldSetNextRevisionCorrectly() throws Exception {
        terminal.setNextRevision(tomorrow, LocalTime.of(10, 30), 123, cip, "Diabetes");
        assertEquals(tomorrow, scheduling.nextRevision);
    }

    @Test
    void shouldThrowExceptionWhenNextRevisionHasOtherDoctor() {
        assertThrows(BadMedicalAppointmentException.class,
                () -> terminal.setNextRevision(tomorrow, LocalTime.of(10, 30), 456, cip, "Diabetes"));
    }

    @Test
    void shouldAccessMedicalSchedulingCorrectly() throws Exception {
        terminal.accessMedicalScheduling();
        assertTrue(scheduling.accessed);
    }

    @Test
    void shouldThrowExceptionWhenEditionIsNotStarted() {
        assertThrows(IllegalStateException.class, () -> terminal.enterMedicineWithGuidelines(productID, instruct, 1));
    }
}
