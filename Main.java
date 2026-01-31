/**
 * Main.java
 * CEN3024 Software Development I
 * Module 2 Assignment Version Control with GitHub
 * 
 * This is a simple program that demonstrates basic Java concepts
 * while learning how to use Git and GitHub for version control.
 * 
 * @author [Krystal]
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, GitHub!");
        System.out.println("This is my first repository.");
        System.out.println();
        
        // Create a Point object to demonstrate OOP
        Point p1 = new Point(3, 4);
        Point p2 = new Point(6, 8);
        
        System.out.println("Point 1: " + p1);
        System.out.println("Point 2: " + p2);
        System.out.println();
        
        // Calculate distance from origin
        System.out.println("Distance of Point 1 from origin: " + p1.distanceFromOrigin());
        System.out.println("Distance of Point 2 from origin: " + p2.distanceFromOrigin());
    }
}
