package tech.Marcel.medicalconsultation;

import tech.Marcel.data.DigitalSignature;
import tech.Marcel.data.HealthCardID;
import tech.Marcel.data.ProductID;
import tech.Marcel.data.ePrescripCode;
import tech.Marcel.exceptions.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MedicalPrescription {
    private final HealthCardID cip; // the healthcard ID of the patient
    private final int membShipNumb; // the membership number of the family doctor
    private final String illness; // illness associated
    private ePrescripCode prescCode; // the prescription code
    private Date prescDate; // the current date
    private Date endDate; // the ending date for the new treatment
    private DigitalSignature eSign; // the eSignature of the doctor
    private final List<PrescriptionLine> line = new ArrayList<>();

    public MedicalPrescription (HealthCardID cip, int mSHn, String ill)
            throws IncorrectParametersException {

        if(cip == null || mSHn <= 0 || ill == null || ill.isBlank()){
            throw new IncorrectParametersException("Los parámetros de la prescripción médica no pueden ser nulos ni vacíos.");
        }

        this.cip = cip;
        this.membShipNumb = mSHn;
        this.illness = ill;
    }
    // Makes some inicialization
    public void addLine(ProductID prodID, String[] instruct, int qt)
            throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException, IncorrectParametersException {
        if(findPrescription(prodID)){
            throw new ProductAlreadyInPrescriptionException("Este Producto ya esta en la prescripcion");
        }
        if(!isValidTakingGuideline(instruct)){
            throw new IncorrectTakingGuidelinesException("Las pautas de administración del medicamento no son correctas");
        }

        PrescriptionLine prescriptionLine = new PrescriptionLine(prodID, createGuideLine(instruct), qt);
        line.add(prescriptionLine);

    }
    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException, DoseMustBePositiveException {

        if(newDose <= 0){
            throw new DoseMustBePositiveException("La dosi tiene que ser mas de 0");
        }

     PrescriptionLine prescriptionLine = findPrescritptionToModify(prodID);
        if (prescriptionLine == null) {
            throw new ProductNotInPrescriptionException( "Este producto no está en la prescripción." );
        }
        prescriptionLine.getGuideline().getPosology().setDose(newDose);
    }

    public void removeLine(ProductID prodID)
            throws ProductNotInPrescriptionException {
        PrescriptionLine prescriptionLine = findPrescritptionToModify(prodID);
        if(prescriptionLine == null){
            throw new ProductNotInPrescriptionException( "Este producto no está en la prescripción." );
        }
        line.remove(prescriptionLine);
    }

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


}
