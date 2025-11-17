import java.util.Scanner;
/**
 * Write a description of class CarpetCostDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CarpetCostDemo
{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter room name: ");
        String name = keyboard.nextLine();
        
        System.out.print("Enter room length: ");
        double length = keyboard.nextDouble();
        
        System.out.print("Enter room width: ");
        double width = keyboard.nextDouble();
        
        System.out.print("Enter room cost per square foot: ");
        double cost = keyboard.nextDouble();
        
        RoomSize temp = new RoomSize(name, length, width);
        CarpetCost masterRoom = new CarpetCost(temp, cost);
        
        System.out.println();
        
        System.out.println(masterRoom);
        
        String var = keyboard.nextLine();
        
        System.out.println();
        
        System.out.print("Enter room name: ");
        name = keyboard.nextLine();
        
        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();
        
        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();
        
        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();
        
        System.out.println();
        
        CarpetCost livingRoom = new CarpetCost(new RoomSize(name, length, width), cost);
        
        System.out.println(livingRoom);
    }
}