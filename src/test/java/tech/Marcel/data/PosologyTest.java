package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.medicalconsultation.FqUnit;
import tech.Marcel.medicalconsultation.Posology;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PosologyTest {

    private Posology posology;

    @BeforeEach
    void setUp() {
        posology = new Posology(2.0f, 3.0f, FqUnit.DAY);
    }

    // CONSTRUCTOR TESTS
    @Test
    void shouldInitializeDoseCorrectly() {
        assertEquals(2.0f, posology.getDose());
    }

    @Test
    void shouldInitializeFrequencyCorrectly() {
        assertEquals(3.0f, posology.getFreq());
    }

    @Test
    void shouldInitializeFrequencyUnitCorrectly() {
        assertEquals(FqUnit.DAY, posology.getFreqUnit());
    }

    // GETTER TESTS
    @Test
    void shouldReturnCorrectFrequencyUnit() {
        assertEquals(FqUnit.DAY, posology.getFreqUnit());
    }
    @Test
    void shouldReturnCorrectDose() {
        assertEquals(2.0f, posology.getDose());
    }

    @Test
    void shouldReturnCorrectFrequency() {
        assertEquals(3.0f, posology.getFreq());
    }

    //SETTER TESTS

    @Test
    void shouldModifyDoseCorrectly() {
        float newDose = 5.0f;
        posology.setDose(newDose);
        assertEquals(newDose, posology.getDose());
    }

    @Test
    void shouldModifyFrequencyCorrectly() {
        float newFreq = 4.0f;
        posology.setFreq(newFreq);
        assertEquals(newFreq, posology.getFreq());
    }

    @Test
    void shouldModifyFrequencyUnitCorrectly() {
        FqUnit newUnit = FqUnit.HOUR;
        posology.setFreqUnit(newUnit);
        assertEquals(newUnit, posology.getFreqUnit());
    }

}
