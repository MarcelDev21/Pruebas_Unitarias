package tech.Marcel.medicalconsultation;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.exceptions.IncorrectParametersException;

public class MedicalHistory {

    private final HealthCardID cip; // the CIP of the patient
    private int membShipNumb; // the membership number of the family doctor
    private String history; // the diverse annotations in the patient’s HCE

    public MedicalHistory (HealthCardID cip, int memberShipNum) throws IncorrectParametersException {
        this.cip = cip;
    }

    // Makes some inicialization
    public void addMedicalHistoryAnnotations (String annot) {

    } // Adds new annotations to the patient history

    public void setNewDoctor (int mshN){

    } // Modifies the family doctor for patient

}
