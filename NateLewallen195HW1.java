// homework completed in Fall 2024
// asks user for rectangle and circle dimensions
// calculates if the rectangle and circle are intersecting

package natelewallen195hw1;

import java.util.Scanner;


public class NateLewallen195HW1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the rectangle properties");
        System.out.println("Rectangle width:");
        double tempW = input.nextDouble();
        System.out.println("Rectangle height:");
        double tempH = input.nextDouble();
        System.out.println("Rectangle X point");
        double tempX = input.nextDouble();
        System.out.println("Rectangle y point");
        double tempY = input.nextDouble();

        Rectangle rec = new Rectangle(tempW, tempH, tempX, tempY);

        System.out.println("Enter the rectangle properties");
        System.out.println("Circle X point");
        tempX = input.nextDouble();
        System.out.println("Circle y point");
        tempY = input.nextDouble();
        System.out.println("Circle radius");
        double tempR = input.nextDouble();

        Circle cir = new Circle(tempX, tempY, tempR);
        boolean run = true;
        while (run) {
            System.out.println("Main Menu");
            System.out.println("1: Change Circle Radius and Center Point");
            System.out.println("2: Change Rectangle Width, Height, and Center Point");
            System.out.println("3: Display Proximity of Rectangle and Circle");
            System.out.println("4: Display Circle Area");
            System.out.println("5: Display Rectangle Area");
            System.out.println("6: Exit");
            
            int userChoice;
            userChoice = input.nextInt();

            switch (userChoice) {
                
                
                case 1: // change circle
                    System.out.println("Enter new circle x point");
                    cir.setX(input.nextInt());
                    System.out.println("Enter new circle y point");
                    cir.setY(input.nextInt());
                    System.out.println("Enter new circle radius");
                    cir.setRadius(input.nextInt());
                    System.out.println("New circle: " + cir.getRadius() + " radius,"
                            + " (" + cir.getX() + ", " + cir.getY() + ") center point");
                    break;
                    
                case 2: // change rectangle
                    System.out.println("Enter new rectangle width");
                    rec.setWidth(input.nextInt());
                    System.out.println("Enter new rectangle height");
                    rec.setHeight(input.nextInt());
                    System.out.println("Enter new rectangle x point");
                    rec.setX(input.nextInt());
                    System.out.println("Enter new rectangle y point");
                    rec.setY(input.nextInt());
                    System.out.println("New rectangle: " + rec.getWidth() + " width, " + rec.getHeight()
                    + " height, (" + rec.getX() + ", " + rec.getY() + ") center point");
                    break;
                    
                    
                case 3: // Display Proximity of Rectangle and Circle
                    // check if contained, if interesecting, or neither
                    if (isContained(rec, cir)) {
                        System.out.println("Fully contained");
                        break;
                    } else if (isIntersecting(rec, cir)) {
                        System.out.println("Intersecting");
                        break;
                    } else {
                        System.out.println("Completely outside");
                    }

                    break;
                    
                case 4:
                    System.out.println("Circle area: " + cir.areaCircle());
                    break;
                
                case 5:
                    System.out.println("Rectangle area: " + rec.areaRectangle());
                    break;
                    
                case 6:
                    run = false;
            }

        }
    }

    public static boolean isContained(Rectangle rec, Circle cir) {
        if (cir.getX() - cir.getRadius() > rec.getX()) { // circle contained on left 
            if (cir.getX() + cir.getRadius() < rec.getX() + rec.getWidth()) { // circle contained on right
                if (cir.getY() + cir.getRadius() < rec.getY()) { // circle contained above
                    if (cir.getY() - cir.getRadius() > rec.getY() - rec.getHeight()) { // circle contained below
                        return true; // if all are contained
                    }
                }
            }
        }
        return false; // if one is false
    }

    public static boolean isIntersecting(Rectangle rec, Circle cir) {
        boolean interX = false;
        boolean interY = false;
        if (cir.getX() < rec.getX()) { // if circle x is left of rec x
            if (cir.getX() + cir.getRadius() >= rec.getX()) { // if circle + radius intersects
                interX = true;
            }
        } else if (cir.getX() > rec.getX()) { // if circle x is right of rec x
            if (cir.getX() - cir.getRadius() <= rec.getX() + rec.getWidth()) {
                interX = true;
            }
        } else { // if circle x is equal to rec x
            interX = true;
        }

        if (cir.getY() < rec.getY()) { // if circle y is lower than rec y
            if (cir.getY() + cir.getRadius() >= rec.getY() - rec.getHeight()) { // if cir y + radius is higher than rec y - height
                interY = true;
            }
        } else if (cir.getY() > rec.getY()) { // if cir y is higher than rec y
            if (cir.getY() - cir.getRadius() <= rec.getY()) { // if cir y = radius is lower than rec y
                interY = true;
            }
        } else { // if cir y is equal to rec y
            interY = true;
        }

        if (interX && interY) {
            return true;
        }
        return false;
    }

    // completely containted
}

class Rectangle {

    private double width;
    private double height;
    private double x;
    private double y;

    // constructor
    public Rectangle(double width, double height, double x, double y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }

    // Getters and setters
    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getY() {
        return y;
    }

    // 
    public double areaRectangle() {
        return width * height;
    }

}

class Circle {

    private double x;
    private double y;
    private double radius;

    // constructor
    public Circle(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    // getters and setters
    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getY() {
        return y;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    // circle area
    public double areaCircle() {
        return Math.PI * (radius * radius);
    }
}
