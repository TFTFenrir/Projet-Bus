package station;

import vehicle.Vehicle;

public class CentreDeControle {
    private static CentreDeControle instance; 

    
    private CentreDeControle() {}

   
    public static CentreDeControle getInstance() {
        if (instance == null) {
            instance = new CentreDeControle(); 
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