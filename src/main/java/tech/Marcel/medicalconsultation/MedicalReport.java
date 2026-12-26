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
    private Graphics resultsGraphic; // Graphic information regarding the medical
    // test, to be added optionally
    private String otherObserv; // Other proper observations
    public MedicalReport (HealthCardID cip, int mSHn, String ill)
            throws IncorrectParametersException {
        this.cip = cip;
        this.membShipNumb = mSHn;
        this.illness = ill;
    }
}
