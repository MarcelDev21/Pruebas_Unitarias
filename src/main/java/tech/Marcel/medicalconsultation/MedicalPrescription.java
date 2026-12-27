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
<<<<<<< Updated upstream
=======

    private PrescriptionLine findPrescritptionToModify(ProductID productID){
        for(PrescriptionLine prescriptionLine : line){
            if(prescriptionLine.getProductID().equals(productID)) {
                return prescriptionLine;
            }
        }
        return null;
    }

    private boolean findPrescription(ProductID productID){
        for(PrescriptionLine  prescriptionLine : line){
            if(prescriptionLine.getProductID().equals(productID)){
                return true;
            }
        }
        return false;
    }

    private boolean isValidTakingGuideline(String[] instruct){
       if(instruct == null || instruct.length == 0){
           return false;
       }
        return true;
    }

    private TakingGuideline createGuideLine (String[] instruct) throws IncorrectTakingGuidelinesException {

        if(instruct == null || instruct.length != 6){
            throw new IncorrectTakingGuidelinesException("Información de administración incompleta.");
        }

        try{
            dayMoment moment = dayMoment.valueOf(instruct[0].trim());
            float duration = Float.parseFloat(instruct[1].trim());
            float dose = Float.parseFloat(instruct[2].trim());
            float freq = Float.parseFloat(instruct[3].trim());
            FqUnit fqUnit = FqUnit.valueOf(instruct[4].trim());
            String instruction = instruct[5].trim();

            if(duration <= 0 || dose <= 0 || freq <= 0){
                throw new IncorrectTakingGuidelinesException("La duración, la dosis y la frecuencia deben ser superiores a 0");
            }

            TakingGuideline guideline = new TakingGuideline(moment,duration,dose,freq,fqUnit,instruction);
            return guideline;
        }catch (IllegalArgumentException | NullPointerException e){
            throw new IncorrectTakingGuidelinesException("incorrect takingGuide line" + e.getMessage());
        }
    }


    public HealthCardID getCip() {
        return cip;
    }

    public String getIllness() {
        return illness;
    }

    public List<PrescriptionLine> getLine() {
        return line;
    }

    public void setPrescCode(ePrescripCode prescCode) {
        this.prescCode = prescCode;
    }

    public void setPrescDate(Date prescDate) {
        this.prescDate = prescDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public void seteSign(DigitalSignature eSign) {
        this.eSign = eSign;
    }


>>>>>>> Stashed changes
}
