public class AirConditioner {
    private boolean isOn = false;  
    
    public int temperature = 0;


    public void turnOn() {
        isOn = true;
    }

  
    public void turnOff() {
        isOn = false;
    }


    public boolean isTurnedOn() {
        return isOn;
    }

     public int getTemperature(int temperature) {
        return temperature;
    }

    public void setTemperature(int temp) {
        if (temp < 16) {
            temperature = 16;
        } 

        else if (temp > 30) {
            temperature = 30;
        } 
        else {
            temperature = temp;
        }
    }



}
