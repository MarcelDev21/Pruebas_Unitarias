package tech.Marcel.services;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.exceptions.BadMedicalAppointmentException;
import tech.Marcel.exceptions.ConnectException;

import java.time.LocalTime;
import java.util.Date;

public interface MedicalAppointmentsScheduling {
    void getCurrentMedicalScheduling() throws ConnectException;
    void setNextRevision (Date d, LocalTime h, int mShN, HealthCardID cip,
                          String illness) throws ConnectException, BadMedicalAppointmentException;
}
