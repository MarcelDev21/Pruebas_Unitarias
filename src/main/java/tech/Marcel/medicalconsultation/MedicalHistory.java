package tech.Marcel.medicalconsultation;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.exceptions.IncorrectParametersException;

public class MedicalHistory {

    private final HealthCardID cip; // the CIP of the patient
    private int membShipNumb; // the membership number of the family doctor
    private String history; // the diverse annotations in the patient’s HCE

    public MedicalHistory (HealthCardID cip, int memberShipNum) throws IncorrectParametersException {

        if(cip == null){
            throw new IncorrectParametersException("Se requiere el CIP de la paciente.");
        }
        if(memberShipNum <= 0){
            throw new IncorrectParametersException("El número de colegiado del médico debe ser positivo");
        }

        this.cip = cip;
        this.membShipNumb = memberShipNum;
        this.history = "";
    }

    // Makes some inicialization
    public void addMedicalHistoryAnnotations (String annot) throws IncorrectParametersException {
        if(annot.isBlank() || annot == null){
            throw new IncorrectParametersException("la anotacion no puede ser vacia");
        }
        if (history.isEmpty()) {
            history = annot;
        } else {
            history = history + "\n" + annot;
        }
    } // Adds new annotations to the patient history

    public void setNewDoctor (int mshN) throws IncorrectParametersException{
        if (mshN <= 0) {
            throw new IncorrectParametersException("The membership number must be positive");
        }

        this.membShipNumb = mshN;
    } // Modifies the family doctor for patient

    public HealthCardID getCip() {
        return cip;
    }

    public int getMembShipNumb() {
        return membShipNumb;
    }

    public String getHistory() {
        return history;
    }
}
