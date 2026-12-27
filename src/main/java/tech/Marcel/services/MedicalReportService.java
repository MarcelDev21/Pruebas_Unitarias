package tech.Marcel.services;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.data.ProductID;
import tech.Marcel.medicalconsultation.MedicalPrescription;
import tech.Marcel.medicalconsultation.MedicalReport;

public interface MedicalReportService {
    MedicalReport getLastMedicalRapport(HealthCardID cip, String illnes);
}
