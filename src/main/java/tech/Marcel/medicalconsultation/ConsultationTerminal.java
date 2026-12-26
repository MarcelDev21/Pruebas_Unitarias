package tech.Marcel.medicalconsultation;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.data.ProductID;
import tech.Marcel.exceptions.*;
import tech.Marcel.services.HealthNationalService;
import tech.Marcel.services.MedicalReportService;

import java.time.LocalTime;
import java.util.Date;

public class ConsultationTerminal {
    private HealthNationalService healthNationalService;
    private MedicalReportService medicalReportService;

    private MedicalPrescription medicalPrescription;
    private MedicalHistory medicalHistory;
    private MedicalReport medicalReport;

    private HealthCardID cip;
    private String illness;
    private boolean editingPrescription = false;
    private ProductID productId;
    // Input events
    public void initRevision(HealthCardID cip, String illness)
            throws ConnectException, HealthCardIDException,
            AnyCurrentPrescriptionException {
        medicalPrescription = this.healthNationalService.getMedicalPrescription(cip, illness);
        medicalHistory = this.healthNationalService.getMedicalHistory(cip);

        this.cip = cip;
        this.illness = illness;
        //this.medicalHistory = history;
        //this.medicalPrescription = prescription;
    }
    public void getLastDiagnTest() throws MedicalReportCorruptedException {
        MedicalReport report = this.medicalReportService.getLastMedicalRapport(cip, illness);
        if(report == null || !cip.equals(report.getCip()) || !illness.equals(report.getIllness())){
            throw new MedicalReportCorruptedException("El informe médico no corresponde a este paciente ni a esta enfermedad");
        }
        //this.medicalReport = report;
        System.out.println(report);
    }
    public void enterDiagnTestAssess(String assessTest) throws IncorrectParametersException {
       medicalHistory.addMedicalHistoryAnnotations(assessTest);
    };

    public void enterMedicalAssessInHistory(String assess) throws IncorrectParametersException {
        medicalHistory.addMedicalHistoryAnnotations(assess);
    };
    public void initMedicalPrescriptionEdition() {
        editingPrescription = true;

    };
    public void enterMedicineWithGuidelines(ProductID prodID, String[] instruct, int qt) throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException, IncorrectParametersException {
        medicalPrescription.addLine(prodID,instruct,qt);
    }
    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException, DoseMustBePositiveException {
        medicalPrescription.modifyDoseInLine(prodID, newDose);
    }
    public void removeLine(ProductID prodID) throws
            ProductNotInPrescriptionException {
        medicalPrescription.removeLine(prodID);
    }
    public void confirmDecision(char y) throws ProductNotInPrescriptionException {
            if(Character.toLowerCase(y) == 'y'){
                medicalPrescription.removeLine(productId);
            }
    }
    public void enterTreatmentEndingDate(Date date) throws
            IncorrectEndingDateException {
        medicalPrescription.set

    }

    public void finishMedicalPrescriptionEdition() {

    }
    public void stampeeSignature()throws eSignatureException {

    }
    public MedicalPrescription sendHistoryAndPrescription()
            throws ConnectException, HealthCardIDException,
            AnyCurrentPrescriptionException,
            IncorrectMedicalPrescriptionException {
        throw new UnsupportedOperationException("TODO: sendHistoryAndPrescription");
    }

    public void printMedicalPrescrip()throws printingException {

    }
    public void accessMedicalScheduling()throws ConnectException {

    }
    public void setNextRevision(Date d, LocalTime h, int mSHn,
                                HealthCardID cip, String ill)
            throws ConnectException,
            BadMedicalAppointmentException {

    }
    public void finishRevision() {

    }
    // internal operations
    private void createMedPrescriptionLine(ProductID prodID,
                                           String[] instruct, int qt)
            throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException {

    }
    private void setPrescDateAndEndDate(Date date)
            throws IncorrectEndingDateException {

    }
    // Setter methods for injecting dependences
}
