package tech.Marcel.doubles;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.medicalconsultation.MedicalHistory;
import tech.Marcel.medicalconsultation.MedicalPrescription;
import tech.Marcel.services.HealthNationalService;

// Stub: returns the values prepared by the test
public class HealthNationalServiceStub implements HealthNationalService {

    public MedicalHistory history;
    public MedicalPrescription prescription;
    public MedicalPrescription sentPrescription;

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip) {
        return history;
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness) {
        return prescription;
    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, MedicalHistory hce, String illness,
                                                          MedicalPrescription mPresc) {
        return sentPrescription;
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc) {
        return ePresc;
    }
}
