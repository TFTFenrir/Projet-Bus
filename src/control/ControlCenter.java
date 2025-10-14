package controle;

import vehicle.Vehicle;

public class ControleCenter {
    private static ControleCenter instance; 

    
    private ControleCenter() {}

   
    public static ControleCenter getInstance() {
        if (instance == null) {
            instance = new ControleCenter(); 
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