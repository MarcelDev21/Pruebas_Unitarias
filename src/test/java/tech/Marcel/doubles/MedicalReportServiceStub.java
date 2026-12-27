package tech.Marcel.doubles;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.medicalconsultation.MedicalReport;
import tech.Marcel.services.MedicalReportService;

public class MedicalReportServiceStub implements MedicalReportService {

    public MedicalReport report;

    @Override
    public MedicalReport getLastMedicalRapport(HealthCardID cip, String illness) {
        return report;
    }
}
