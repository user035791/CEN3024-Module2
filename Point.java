/**
 * Point.java
 * CEN3024 Software Development I
 * Module 2 Assignment Version Control with GitHub
 * 
 * This class represents a point in 2D space with x and y coordinates.
 * It demonstrates encapsulation and basic OOP principles.
 * 
 * @author [Krystal]
 * @version 1.0
 */
public class Point {
    // Private instance variables (encapsulation)
    private double x;
    private double y;
    
    /**
     * Default constructor creates a point at the origin (0, 0)
     */
    public Point() {
        this.x = 0;
        this.y = 0;
    }
    
    /**
     * Parameterized constructor creates a point at specified coordinates
     * @param x The x-coordinate
     * @param y The y-coordinate
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Gets the x-coordinate
     * @return The x-coordinate value
     */
    public double getX() {
        return x;
    }
    
    /**
     * Sets the x-coordinate
     * @param x The new x-coordinate value
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Gets the y-coordinate
     * @return The y-coordinate value
     */
    public double getY() {
        return y;
    }
    
    /**
     * Sets the y-coordinate
     * @param y The new y-coordinate value
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Calculates the distance from this point to the origin (0, 0)
     * Uses the Pythagorean theorem: distance = sqrt(x^2 + y^2)
     * @return The distance from origin
     */
    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
    
    /**
     * Calculates the distance from this point to another point
     * @param other The other point
     * @return The distance between the two points
     */
    public double distanceTo(Point other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * Returns a string representation of the point
     * @return String in format "(x, y)"
     */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
