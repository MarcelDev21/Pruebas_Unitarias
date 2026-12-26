package tech.Marcel.medicalconsultation;

import tech.Marcel.data.DigitalSignature;
import tech.Marcel.data.HealthCardID;
import tech.Marcel.data.ProductID;
import tech.Marcel.data.ePrescripCode;
import tech.Marcel.exceptions.IncorrectParametersException;
import tech.Marcel.exceptions.IncorrectTakingGuidelinesException;
import tech.Marcel.exceptions.ProductAlreadyInPrescriptionException;
import tech.Marcel.exceptions.ProductNotInPrescriptionException;

import java.util.Date;

public class MedicalPrescription {
    private final HealthCardID cip; // the healthcard ID of the patient
    private final int membShipNumb; // the membership number of the family doctor
    private final String illness; // illness associated
    private ePrescripCode prescCode; // the prescription code
    private Date prescDate; // the current date
    private Date endDate; // the ending date for the new treatment
    private DigitalSignature eSign; // the eSignature of the doctor

    public MedicalPrescription (HealthCardID cip, int mSHn, String ill)
            throws IncorrectParametersException {
        this.cip = cip;
        this.membShipNumb = mSHn;
        this.illness = ill;
    }
    // Makes some inicialization
    public void addLine(ProductID prodID, String[] instruct, int qt)
            throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException {

    }
    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException {

    }
    public void removeLine(ProductID prodID)
            throws ProductNotInPrescriptionException {

    }
}
