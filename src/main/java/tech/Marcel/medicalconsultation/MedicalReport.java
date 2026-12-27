package tech.Marcel.medicalconsultation;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.exceptions.IncorrectParametersException;

import java.awt.Graphics;

public class MedicalReport {
    private final HealthCardID cip; // the healthcard ID of the patient
    private String nameTech; // The name of the technician who realize the test
    private final int membShipNumb; // the membership number of the family
    // doctor who asked for the diagnostic test
    private final String illness; // illness associated
    private String resultsAssesm; // laboratory technician’s textual assessments
    private Graphics resultsGraphic;
    private String otherObserv;
    public MedicalReport (HealthCardID cip, int mSHn, String ill)
            throws IncorrectParametersException {

        if (cip == null) {
            throw new IncorrectParametersException("The CIP of the patient is required");
        }
        if (mSHn <= 0) {
            throw new IncorrectParametersException("The membership number of the doctor must be positive");
        }
        if (ill == null || ill.isBlank()) {
            throw new IncorrectParametersException("The illness is required");
        }

        this.cip = cip;
        this.membShipNumb = mSHn;
        this.illness = ill;
    }

    public HealthCardID getCip() {
        return cip;
    }

    public String getNameTech() {
        return nameTech;
    }

    public int getMembShipNumb() {
        return membShipNumb;
    }

    public String getIllness() {
        return illness;
    }

    public String getResultsAssesm() {
        return resultsAssesm;
    }

    public Graphics getResultsGraphic() {
        return resultsGraphic;
    }

    public String getOtherObserv() {
        return otherObserv;
    }

    public void setOtherObserv(String otherObserv) {
        this.otherObserv = otherObserv;
    }

    public void setResultsGraphic(Graphics resultsGraphic) {
        this.resultsGraphic = resultsGraphic;
    }

    public void setNameTech(String nameTech) {
        this.nameTech = nameTech;
    }

    public void setResultsAssesm(String resultsAssesm) {
        this.resultsAssesm = resultsAssesm;
    }
}
