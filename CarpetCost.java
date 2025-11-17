
/**
 * Has 2 fields, one is an object of RoomSize, and another is a double
 * for the cost
 * Constructor requires that both of these data types be given when
 * creating an object
 * getCost() which returns the total cost 
 * toString returns information from Roomsize and cost
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 11/16/2025
 */
public class CarpetCost
{
    // instance variables - replace the example below with your own
    private RoomSize size;
    private double costPerSqFt;

    /**
     * Constructor that sets size to the inputted object, and cost
     * 
     * @param area object creation requires an object of RoomSize
     * @param cost is the cost per square foot
     */
    public CarpetCost(RoomSize area, double cost)
    {
        size = new RoomSize(area);
        costPerSqFt = cost;
    }

    /**
     * Gets the total cost by multiplying the cost per square foot
     * by the area
     * 
     *@returns a double that represents the total cost
     */
    public double getCost()
    {
        return costPerSqFt * size.getArea();
    }
    
    /**
     * prints out necessary information on the object
     * 
     * @return a string partially consisting of values from RoomSize
     */
    public String toString(){
        String str = "\nCost: " + costPerSqFt +
                        "\nTotal Cost: $" + String.format("%,.2f", getCost());
        return size.toString() + str;
    }
}