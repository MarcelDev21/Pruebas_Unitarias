package tech.Marcel.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.Marcel.medicalconsultation.FqUnit;
import tech.Marcel.medicalconsultation.Posology;
import tech.Marcel.medicalconsultation.TakingGuideline;
import tech.Marcel.medicalconsultation.dayMoment;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TakingGuideLineTest {

    private TakingGuideline guideline;

    @BeforeEach
    void setUp() {
        guideline = new TakingGuideline(
                dayMoment.BEFORELUNCH,
                15.0f, 2.0f, 3.0f,
                FqUnit.DAY,
                "Tomar con agua");
    }

    // CONSTRUCTOR AND GETTER TESTS
    @Test
    void shouldInitializeDayMomentCorrectly() {
        assertEquals(dayMoment.BEFORELUNCH, guideline.getdMoment());
    }

    @Test
    void shouldInitializeDurationCorrectly() {
        assertEquals(15.0f, guideline.getDuration());
    }

    @Test
    void shouldInitializePosologyCorrectly() {
        assertEquals(2.0f, guideline.getPosology().getDose());
        assertEquals(3.0f, guideline.getPosology().getFreq());
        assertEquals(FqUnit.DAY, guideline.getPosology().getFreqUnit());
    }

    @Test
    void shouldInitializeInstructionsCorrectly() {
        assertEquals("Tomar con agua", guideline.getInstructions());
    }

    // SETTER TESTS
    @Test
    void shouldModifyDayMomentCorrectly() {
        dayMoment newMoment = dayMoment.AFTERDINNER;
        guideline.setdMoment(newMoment);
        assertEquals(newMoment, guideline.getdMoment());
    }

    @Test
    void shouldModifyDurationCorrectly() {
        float newDuration = 30.0f;
        guideline.setDuration(newDuration);
        assertEquals(newDuration, guideline.getDuration());
    }

    @Test
    void shouldModifyPosologyCorrectly() {
        Posology newPosology = new Posology(5.0f, 4.0f, FqUnit.HOUR);
        guideline.setPosology(newPosology);
        assertEquals(newPosology, guideline.getPosology());
    }

    @Test
    void shouldModifyInstructionsCorrectly() {
        String newInstructions = "Tomar sin agua";
        guideline.setInstructions(newInstructions);
        assertEquals(newInstructions, guideline.getInstructions());
    }
}
