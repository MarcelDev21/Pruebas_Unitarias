package tech.Marcel.services;

public interface HealthNationalService {
    MedicalHistory getMedicalHistory (HealthCardID cip)
            throws ConnectException, HealthCardIDException;
    MedicalPrescription5 getMedicalPrescription(HealthCardID cip, String illness)
            throws ConnectException, HealthCardIDException,
            AnyCurrentPrescriptionException;
    MedicalPrescription6 sendHistoryAndPrescription(HealthCardID cip,
                                                    History hce, String illness, MedicalPrescription mPresc)
            throws IncorrectMedicalPrescriptionException,
            HealthCardIDException, AnyCurrentPrescriptionException,
            ConnectException;
    // Internal operation
    MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc)
            throws IncorrectMedicalPrescriptionException,
            HealthCardIDException, AnyCurrentPrescriptionException,
            ConnectException;
}
