package user;

/**
 * class for StudentUser object
 */
public class StudentUser extends User{

    /** Amount of money earned by a StudentUser at creation */
    public static double STUDENTUSER_BASEMONEY = 300;

    /** Reduction earned by the user */
    public static double STUDENTUSER_REDUCTION = 0.1;

    /**
     * build a StudentUser object with a given name
     * 
     * @param name - the user's name
     */
    public StudentUser(String name) {
        super(name);
        this.money = STUDENTUSER_BASEMONEY;
        this.reduction = STUDENTUSER_REDUCTION;
    }

    /**
     * Give a String representation of a User object
     * @return a string representation
     */
    @Override
    public String toString() {
        return this.name + "(Student User)";
    }
}