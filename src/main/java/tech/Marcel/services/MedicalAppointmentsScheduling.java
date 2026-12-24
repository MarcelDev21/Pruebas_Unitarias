package tech.Marcel.services;

public interface MedicalAppointmentsScheduling {
    void getCurrentMedicalScheduling() throws ConnectException;
    void setNextRevision (Date d, LocalTime h, int mShN, HealthCardID cip,
                          String illness) throws ConnectException, BadMedicalAppointmentException;
}
