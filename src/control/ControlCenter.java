package control;

import vehicle.Vehicle;

public class ControlCenter {
    private static ControlCenter instance; 

    
    private ControlCenter() {}

   
    public static ControlCenter getInstance() {
        if (instance == null) {
            instance = new ControlCenter(); 
        }
        return instance;
    }


    public void redistribution() {
        // TODO
    }

    public void SendOperator(){
        // TODO
    }

    public void FreeToRented(Vehicle vehicle){
        // TODO
    }
}