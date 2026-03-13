public class AirConditioner {
    private boolean isOn = false;  
    
    public int temperature = 16;


    public void turnOn() {
        isOn = true;
    }

  
    public void turnOff() {
        isOn = false;
    }


    public boolean isTurnedOn() {
        return isOn;
    }

    

    public int setTemperatureLimit(int temp) {
        if (temp < 16) {
            temperature = 16;
        } 

        else if (temp > 30) {
            temperature = 30;
        } 
        else {
            temperature = temp;
        }
            return temperature;
    }



}
