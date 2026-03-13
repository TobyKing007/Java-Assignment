import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class AirConditionerTest {

    @Test
    public void testACTurnsOn() {
        AirConditioner acTest = new AirConditioner();
        acTest.turnOn();
        assertTrue(acTest.isTurnedOn());
    }

    @Test
    public void testACTurnsOff() {
        AirConditioner acTest = new AirConditioner();
        acTest.turnOn();
        acTest.turnOff();
        assertFalse(acTest.isTurnedOn());
    }


    @Test
    public void testGetTemperature(16) {
        AirConditioner acTest = new AirConditioner();
        int expectedNumber = 16;
        int actualNumber = acTest.getTemperature();
        assertEquals(expectedNumber, actualNumber);
    }

    @Test
    public void testAcLimits() {
        AirConditioner acTest = new AirConditioner();
        int expectedNumber = 16;
        int actualNumber = acTest.setTemperature();
        assertEquals(expectedNumber, actualNumber);

        expectedNumber = 30;
        actualNumber = acTest.setTemperature();
        assertEquals(expectedNumber, actualNumber);
    }



}
