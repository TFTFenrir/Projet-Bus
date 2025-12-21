import control.ControlCenter;
import control.redistribution.RoundRobinRedistributionStrategy;
import simulation.Simulation;


public class Main {

    public static int MAX_ITERATION = 200;
    public static int MAX_STATION = 50;


    private static void showUsage() {
        System.out.println("Usage : java -classpath classes Main {NB_ITERATION} {NB_STATIONS} {NB_USER} {OPTION}\n" +
                "Or : make run ARGS='{NB_ITERATION} {NB_STATIONS} {NB_USER} {OPTION}'\n" +
                "where :\n" +
                "{NB_ITERATION} -> Number of iteration you want in the Simulation. Must be between 1 and " + MAX_ITERATION + "\n" +
                "{NB_STATION} -> Number of Station you want in the Simulation. Must be between 1 and " + MAX_STATION + "\n" +
                "{NB_USER} -> Number of User you want in the Simulation. Must be between 1 and " + Simulation.BASE_NAME.length + "\n" +
                "{OPTION} \"-i\" if you want the simulation to be interactive, otherwise nothing.");
    }

    public static void main(String[] args) throws Exception{
        boolean interactive = false;
        if ( !(args.length == 3 || args.length == 4)
        || Integer.parseInt(args[0]) < 1 || Integer.parseInt(args[0]) > MAX_ITERATION
        || Integer.parseInt(args[1]) < 1 || Integer.parseInt(args[1]) > MAX_STATION
        || Integer.parseInt(args[2]) < 1 || Integer.parseInt(args[2]) > Simulation.BASE_NAME.length) {
            showUsage();
            return;
        }
        if (args.length == 4 && args[3].equals("-i")) {
            interactive = true;
        }
        Simulation simulation = new Simulation(Integer.parseInt(args[0]),Integer.parseInt(args[1]),Integer.parseInt(args[2]), interactive);
        simulation.run();
    }
}
