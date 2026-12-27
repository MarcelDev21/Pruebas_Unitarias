package tech.Marcel.medicalconsultation;

import tech.Marcel.data.DigitalSignature;
import tech.Marcel.data.HealthCardID;
import tech.Marcel.data.ProductID;
import tech.Marcel.exceptions.*;
import tech.Marcel.services.HealthNationalService;
import tech.Marcel.services.MedicalAppointmentsScheduling;
import tech.Marcel.services.MedicalReportService;

import java.time.LocalTime;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class ConsultationTerminal {
    private HealthNationalService healthNationalService;
    private MedicalReportService medicalReportService;
    private MedicalAppointmentsScheduling medicalAppointmentsScheduling;

    private MedicalPrescription medicalPrescription;
    private MedicalHistory medicalHistory;
    private MedicalReport medicalReport;

    private HealthCardID cip;
    private String illness;
    private boolean editingPrescription = false;
    private ProductID productId;
    private DigitalSignature digitalSignature;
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
        checkEditingPrescription();
        createMedPrescriptionLine(prodID,instruct,qt);
    }
    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException, DoseMustBePositiveException {
        checkEditingPrescription();
        medicalPrescription.modifyDoseInLine(prodID, newDose);
    }
    public void removeLine(ProductID prodID) throws
            ProductNotInPrescriptionException {
        checkEditingPrescription();
        boolean found = false;
        for(PrescriptionLine line : medicalPrescription.getLine()){
            if(line.getProductID().equals(prodID)){
                found = true;
            }
        }
        if(!found){
            throw new ProductNotInPrescriptionException("Este producto no está en la prescripción.");
        }
        productId = prodID; // removed when the doctor confirms (confirmDecision)
    }
    public void confirmDecision(char y) throws ProductNotInPrescriptionException {
            if(Character.toLowerCase(y) == 'y'){
                medicalPrescription.removeLine(productId);
            }
            productId = null;
    }
    public void enterTreatmentEndingDate(Date date) throws
            IncorrectEndingDateException {
        setPrescDateAndEndDate(date);
    }

    public void finishMedicalPrescriptionEdition() {
        editingPrescription = false;
    }
    public void stampeeSignature()throws eSignatureException {
        if(digitalSignature == null){
            throw new eSignatureException("La firma electrónica del médico no está disponible.");
        }
        medicalPrescription.seteSign(digitalSignature);
    }
    public MedicalPrescription sendHistoryAndPrescription()
            throws ConnectException, HealthCardIDException,
            AnyCurrentPrescriptionException,
            IncorrectMedicalPrescriptionException {
        //throw new UnsupportedOperationException("TODO: sendHistoryAndPrescription");

        MedicalPrescription prescription = this.healthNationalService.sendHistoryAndPrescription(cip, medicalHistory, illness, medicalPrescription);
        if(prescription == null ){
            throw new IncorrectMedicalPrescriptionException("El HNS no asignó un código de tratamiento.");
        }
        medicalPrescription = prescription;
        return prescription;

    }

    public void printMedicalPrescrip() throws printingException, ConnectException {

    }
    public void accessMedicalScheduling()throws ConnectException {
        medicalAppointmentsScheduling.getCurrentMedicalScheduling();
    }
    public void setNextRevision(Date d, LocalTime h, int mSHn,
                                HealthCardID cip, String ill)
            throws ConnectException,
            BadMedicalAppointmentException {
        if (!this.cip.equals(cip) || !this.illness.equals(ill) || medicalHistory.getMembShipNumb() != mSHn) {
            throw new BadMedicalAppointmentException("El médico, el paciente o la enfermedad no coinciden con la revisión actual.");
        }
      medicalAppointmentsScheduling.setNextRevision(d,h,mSHn,cip,ill);
    }
    public void finishRevision() {
        medicalHistory = null;
        medicalPrescription = null;
        medicalReport = null;
    }
    // internal operations
    private void checkEditingPrescription() {
        if(!editingPrescription){
            throw new IllegalStateException("La edición de la prescripción médica no está iniciada");
        }
    }
    private void createMedPrescriptionLine(ProductID prodID,
                                           String[] instruct, int qt)
            throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException, IncorrectParametersException {
        medicalPrescription.addLine(prodID, instruct, qt);
    }

    private void setPrescDateAndEndDate(Date date) throws IncorrectEndingDateException{
        Date now = new Date();
        if (date == null || !date.after(now)) {
            throw new IncorrectEndingDateException("Invalid ending date");
        }
        medicalPrescription.setPrescDate(now);
        medicalPrescription.setEndDate(date);
    }
    // Setter methods for injecting dependences
    public void setDigitalSignature(DigitalSignature digitalSignature) {
        this.digitalSignature = digitalSignature;
    }
    public void setHealthNationalService(HealthNationalService healthNationalService) {
        this.healthNationalService = healthNationalService;
    }
    public void setMedicalReportService(MedicalReportService medicalReportService) {
        this.medicalReportService = medicalReportService;
    }
    public void setMedicalAppointmentsScheduling(MedicalAppointmentsScheduling medicalAppointmentsScheduling) {
        this.medicalAppointmentsScheduling = medicalAppointmentsScheduling;
    }
}
