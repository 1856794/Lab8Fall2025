
/**
 * fields for name length and width, with a constructor that requires all 
 * three be given
 * copy constructor that makes a deep copy of the inputted object
 * getArea multiplies length and width to return area
 * toString returns important information on the object
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 11/16/2025
 */
public class RoomSize
{
    // instance variables - replace the example below with your own
    private String name;
    private double length, width;

    /**
     * Constructor for objects of class RoomSize
     * 
     * @param inName the name for the Room
     * @param inLen the length for the room
     * @param inWidth the width for the room
     */
    public RoomSize(String inName, double inLen, double inWidth)
    {
        // initialise instance variables
        name = inName;
        length = inLen;
        width = inWidth;
    }
    
    /**
     * Copy constructor
     * when the parameter is an object of RoomSize, an object is
     * created with the same fields as the inputted object
     * 
     * @param object2 a RoomSize object, which will have its fields copied
     */
    public RoomSize(RoomSize object2){
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }
    
    
    /**
     * calculates area with length and width and returns it
     * 
     * @return the length times width which is area
     */
    public double getArea()
    {
        return length * width;
    }
    
    /**
     * returns important information on the object
     * 
     * @return a string of information about the object
     */
    public String toString(){
        String str = "Room name: " + name + 
                        "\nLength: " + length + 
                        "\nWidth: " + width +
                        "\nArea: " + String.format("%.2f",getArea());
        return str;
    }
}