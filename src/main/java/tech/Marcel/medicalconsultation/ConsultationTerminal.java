package tech.Marcel.medicalconsultation;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.data.ProductID;
import tech.Marcel.exceptions.AnyCurrentPrescriptionException;
import tech.Marcel.exceptions.BadMedicalAppointmentException;
import tech.Marcel.exceptions.ConnectException;
import tech.Marcel.exceptions.HealthCardIDException;
import tech.Marcel.exceptions.IncorrectEndingDateException;
import tech.Marcel.exceptions.IncorrectMedicalPrescriptionException;
import tech.Marcel.exceptions.IncorrectTakingGuidelinesException;
import tech.Marcel.exceptions.MedicalReportCorruptedException;
import tech.Marcel.exceptions.ProductAlreadyInPrescriptionException;
import tech.Marcel.exceptions.ProductNotInPrescriptionException;
import tech.Marcel.exceptions.eSignatureException;
import tech.Marcel.exceptions.printingException;

import java.time.LocalTime;
import java.util.Date;

public class ConsultationTerminal {

    // Input events
    public void initRevision(HealthCardID cip, String illness)
            throws ConnectException, HealthCardIDException,
            AnyCurrentPrescriptionException {

    }
    public void getLastDiagnTest() throws MedicalReportCorruptedException {

    }
    public void enterDiagnTestAssess(String assessTest) {

    };

    public void enterMedicalAssessInHistory(String assess) {

    };
    public void initMedicalPrescriptionEdition() {

    };
    public void enterMedicineWithGuidelines(ProductID prodID, String[] instruct,
                                            int qt) throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException {

    }
    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException {

    }
    public void removeLine(ProductID prodID) throws
            ProductNotInPrescriptionException {

    }
    public void confirmDecision(char y) {

    }
    public void enterTreatmentEndingDate(Date date) throws
            IncorrectEndingDateException {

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
