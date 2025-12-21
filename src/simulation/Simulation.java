package simulation;

import control.ControlCenter;
import control.operator.Operator;
import control.operator.Reparer;
import control.operator.Thief;
import control.redistribution.RoundRobinRedistributionStrategy;
import exception.*;
import factory.FactoryRegistry;
import station.Station;
import user.User;
import user.factory.UserFactory;
import vehicle.Vehicle;

import java.util.*;

/**
 * Main class for the global simulation
 */
public class Simulation {

    /** List for Users's name possibilities */
    public final static String[] BASE_NAME = {
            "Guillaume", "Ismael", "All Might", "Steve", "Dean",
            "Rick", "Walter", "Edward", "Cole", "Kai",
            "Jay", "Zane", "Julius", "Danny", "Alex Louis Armstrong",
            "Roy Mustang", "Van Hohenheim", "Barry", "Oliver", "Tony",
            "Jerry", "Hopper"

    };
    /** Set for already used names */
    private final Set<String> usedNames = new HashSet<>();

    /** The current time */
    private int currentTime = 0;
    /** The endTime */
    private final int endTime;
    /** The number of Stations in the simulation */
    private final int nbStations;
    /** Number of Users in the simulation */
    private final int nbUsers;
    /** The Reparer in the simulation */
    private Reparer reparer;
    /** The map with each User associate to the vehicle they're actually renting */
    private Map<User, Vehicle> renting;
    /** Random object */
    private final Random random = new Random();
    /** The instance of Control Center that is used in the simulation */
    private ControlCenter cc;
    /** The operators list **/
    private List<Operator> operators;
    /** The interactive option */
    private boolean interactive;

    /**
     * Build a Simulation object with the given endTime, nbStations and nbUsers
     * @param endTime - the given endTime
     * @param nbStations - the number of stations in the Simulation
     * @param nbUsers - the number of Users in the Simulation
     * @param interactive - the interactive option
     */
    public Simulation(int endTime,int nbStations, int nbUsers, boolean interactive) {
        this.endTime = endTime;
        this.nbStations = nbStations;
        this.nbUsers = nbUsers;
        this.interactive = interactive;
        this.renting = new HashMap<>();
    }

    /**
     * Get a random name and add it to already used names set
     * @return a random name of the list
     */
    private String nextName() {
        String name = BASE_NAME[random.nextInt(BASE_NAME.length)];
        while (usedNames.contains(name)) {
            name = BASE_NAME[random.nextInt(BASE_NAME.length)];
        }
        usedNames.add(name);
        return name;
    }

    /**
     * Initialize the Simulation
     */
    private void init() {
        System.out.println("---------- Initialization ----------");
        System.out.println("----- First distribution in stations -----");
        this.cc = ControlCenter.getInstance(this.nbStations);
        // Initialisation of operators
        this.operators = new ArrayList<>();
        this.operators.add(new Thief(this.cc));
        reparer = new Reparer(this.cc);
        this.operators.add(reparer);
        // WE CHOOSE HERE TO USE ROUND ROBIN STRATEGY, BUT WE WAN CHANGE IF WE WANT TO
        this.cc.setRedistributionStrategy(new RoundRobinRedistributionStrategy());
        this.cc.redistribution();
        System.out.println("----- Creation of each users -----");
        List<UserFactory> factories = FactoryRegistry.getUserFactories();
        String name;
        User user;
        for (int i = 0; i < nbUsers; i++) {
            name = nextName();
            user = factories.get(random.nextInt(factories.size())).createUser(name);
            System.out.println("-> " + user);
            this.renting.put(user,null);
        }
    }

    /**
     * Represent a User's action in the simulation
     */
    private void userAction(User user) {
        if (this.renting.get(user) == null) {
            try {
                Station station = this.cc.getStations().get(random.nextInt(this.nbStations));
                Vehicle vehicle = station.rentVehicle(user);
                this.renting.remove(user);
                this.renting.put(user,vehicle);
            } catch (EmptyStationException e) {
                System.err.println(user + " tried to rent a vehicle in an empty Station ! He should go rent one in another station...");
            } catch (VehicleStateException e) {
                System.err.println(user + " tried to rent an Unavailable vehicle ! He should go rent another one...");
                System.err.println(e.getMessage());
            } catch (FreeSpotException e) {
                System.err.println(user + " tried to rent an invisible vehicle ! We should tell him it's not possible...");
            }
        } else {
            try {
                Station station = this.cc.getStations().get(random.nextInt(this.nbStations));
                station.depositVehicle(this.renting.get(user));
                this.renting.remove(user);
                this.renting.put(user,null);
            } catch (FullStationException e) {
                System.err.println(user + " tried to deposit a vehicle in a full Station ! Does he not see we do not have enough place?");
            } catch (TakenSpotException e) {
                System.err.println(user + " apparently tried to merge two vehicle ! Maybe he think he's an alchemist...");
            } catch (VehicleStateException e) {
                System.err.println(user + " tried to deposit a non-Located vehicle ! Is he crazy or something ?");
            }
        }
    }

    /**
     * Show users actual status
     */
    private void showUsers() {
        System.out.println("----- Users's Status -----");
        for (User user : this.renting.keySet()) {
            System.out.println("-> " + user + ((this.renting.get(user)==null)?" is not actually renting a vehicle":(" is actually renting " + this.renting.get(user))));
        }
        System.out.println("-----");
    }

    /**
     * Show stations actual status
     */
    private void showStations() {
        System.out.println("----- Stations's Status -----");
        for (Station station : this.cc.getStations()) {
            System.out.println(station);
        }
        System.out.println("-----");
    }

    /**
     * Show Vehicle List to be repaired
     */
    private void showReparation() {
        System.out.println("----- Reparations List ----- ");
        for (Vehicle v : this.reparer.getVehiclesToRepair().keySet()){
            System.out.println("Time before being repaired : " + v + " -> " + this.reparer.getVehiclesToRepair().get(v));
        } 
        System.out.println("-----");
    } 

    /**
     * Represent a loop of time unity
     */
    private void oneLoop() {
        // First idea
        /**
        for (User user : Set.copyOf(this.renting.keySet())) {
            // One chance on 3 that a user will do an action during a timelapse
            if (random.nextInt(3) == 2) {
                this.userAction(user);
            }
        }
         */
        // Second idea
        int minAction = nbUsers / 2;
        int nbAction = random.nextInt(nbUsers-minAction) + minAction;
        for (int i=0; i<nbAction; i++) {
            User user = List.copyOf(this.renting.keySet()).get(random.nextInt(nbUsers));
            this.userAction(user);
        }
        // Each station make their report
        for (Station station : this.cc.getStations()) {
            station.checkState();
        }
        // Each Visitor use his visit method
        for (Operator ope : this.operators) {
            ope.act();
        }
        if (interactive) {
            boolean next = false;
            String input;
            while (!next) {
                System.out.println("Choose an option : [S] Stations Status, [U] Users Status, [R] Reparations Status, [Anything else] Continue :");
                input = Input.readString().toUpperCase();
                switch (input) {
                    case "S":
                        this.showStations();
                        continue;
                    case "U":
                        this.showUsers();
                        continue;
                    case "R" :
                        this.showReparation();
                        continue;
                    default:
                        next = true;
                }
            }
        }
    }

    /**
     * Run all the simulation
     */
    public void run() {
        this.init();
        while (currentTime < endTime) {
            System.out.println("---------- Time n°" + (currentTime+1) + " ----------");
            this.oneLoop();
            currentTime++;
        }
        System.out.println("The simulation is now finished, thanks for watching !");
        ControlCenter.reset();
    }
}
