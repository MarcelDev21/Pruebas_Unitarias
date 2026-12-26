package tech.Marcel.services;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.exceptions.AnyCurrentPrescriptionException;
import tech.Marcel.exceptions.ConnectException;
import tech.Marcel.exceptions.HealthCardIDException;
import tech.Marcel.exceptions.IncorrectMedicalPrescriptionException;
import tech.Marcel.medicalconsultation.MedicalHistory;
import tech.Marcel.medicalconsultation.MedicalPrescription;

public interface HealthNationalService {
    MedicalHistory getMedicalHistory (HealthCardID cip)
            throws ConnectException, HealthCardIDException;
    MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness)
            throws ConnectException, HealthCardIDException,
            AnyCurrentPrescriptionException;
    MedicalPrescription sendHistoryAndPrescription(HealthCardID cip,
                                                    MedicalHistory hce, String illness, MedicalPrescription mPresc)
            throws IncorrectMedicalPrescriptionException,
            HealthCardIDException, AnyCurrentPrescriptionException,
            ConnectException;
    // Internal operation
    MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription ePresc)
            throws IncorrectMedicalPrescriptionException,
            HealthCardIDException, AnyCurrentPrescriptionException,
            ConnectException;
}
