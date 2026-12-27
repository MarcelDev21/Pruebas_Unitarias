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
<<<<<<< Updated upstream
    public void addMedicalHistoryAnnotations (String annot) {

=======
    public void addMedicalHistoryAnnotations (String annot) throws IncorrectParametersException {
        if(annot == null || annot.isBlank()){
            throw new IncorrectParametersException("la anotacion no puede ser vacia");
        }
        if (history.isEmpty()) {
            history = annot;
        } else {
            history = history + "\n" + annot;
        }
>>>>>>> Stashed changes
    } // Adds new annotations to the patient history

    public void setNewDoctor (int mshN){

    } // Modifies the family doctor for patient

}
