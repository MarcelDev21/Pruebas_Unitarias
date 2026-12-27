package tech.Marcel.doubles;

import tech.Marcel.data.HealthCardID;
import tech.Marcel.services.MedicalAppointmentsScheduling;

import java.time.LocalTime;
import java.util.Date;

public class MedicalAppointmentsSchedulingSpy implements MedicalAppointmentsScheduling {

    public boolean accessed = false;
    public Date nextRevision;

    @Override
    public void getCurrentMedicalScheduling() {
        accessed = true;
    }

    @Override
    public void setNextRevision(Date d, LocalTime h, int mShN, HealthCardID cip, String illness) {
        nextRevision = d;
    }
}
