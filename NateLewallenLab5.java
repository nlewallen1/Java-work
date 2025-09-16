// completed in fall 2024
// display information about points using a 2d array
package natelewallenlab5;

import java.util.Scanner;

public class NateLewallenLab5 {

    public static void main(String[] args) {
        PointList pl = new PointList();

        Scanner input = new Scanner(System.in);
        boolean end = false;

        while (!end) {
            System.out.println("1. Determine if all points are on the same line (excluding diagonal lines).");
            System.out.println("2. Find the two points that are furthest apart.");
            System.out.println("3. Determine the most central point to the others and find its shortest distance.");
            System.out.println("4. Quit.");
            
            int userChoice = input.nextInt();
            
            switch(userChoice) {
                case 1:
                    pl.lineCheck();
                    break;
                case 2:
                    pl.farthestPs();
                    break;
                case 3:
                    pl.mostCentral();
                    break;
                case 4:
                    end = true;
                    
            }
            
        }
    }

}

class PointList {

    //data member 
    double points[][];

    //constructor 
    public PointList() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of points:");
        int numPoint = input.nextInt();
        points = new double[numPoint][2];
        for (int i = 0; i < points.length; i++) {
            System.out.println("[POINT " + (i + 1) + "]");
            System.out.println("Enter the coordinates of a point:");
            System.out.println("Enter the x value: ");
            points[i][0] = input.nextDouble();
            System.out.println("Enter the y value: ");
            points[i][1] = input.nextDouble();
        }
    }

    public boolean sameVert() {
        // if the x values are in line, vertical 
        // if the y values are in line, horizontal
        for (int i = 0; i < points.length - 1; i++) {
            if (points[i][0] != points[i + 1][0]) {
                return false;
            }

        }
        return true;
    }

    public boolean sameHorz() {
        // if the y values are in line, horizontal
        for (int i = 0; i < points.length - 1; i++) {
            if (points[i][1] != points[i + 1][1]) {
                return false;
            }
        }
        return true;
    }

    public void lineCheck() {
        if (sameVert()) { // if vertical line
            System.out.println("All points on the same vertical line.");
        } else if (sameHorz()) { // if horizontal line
            System.out.println("All points on the same horizontal line.");
        } else { // if neither
            System.out.println("Points are not on the same line.");
        }
    }

    public double distance(double[] p1, double[] p2) {
        double x = Math.pow((p1[0] - p2[0]), 2);
        double y = Math.pow((p1[1] - p2[1]), 2);

        return Math.sqrt(x + y);
    }

    public void farthestPs() {
        // starting at first point, check distance to other points
        // from second point, check distance to the other points
        // until end point store which two points had the furthest
        // distance and which points they were
        double dist = 0;
        double[] p1Display = {0, 0};
        double[] p2Display = {0, 0};

        for (int i = 0; i < points.length; i++) {
            double[] p1 = {points[i][0], points[i][1]}; // choose point for comparison
            for (int j = 1; j < points.length; j++) {
                double[] p2 = {points[j][0], points[j][1]};
                if (distance(p1, p2) > dist) {
                    dist = distance(p1, p2);
                    p1Display = p1;
                    p2Display = p2;
                }
            }
        }

        //  System.out.println("The furthest points are: (" + p1Display + "), (" + p2Display
        //          + ") (Distance: " + dist + ".");
        System.out.print("The furthest points are: (");
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                System.out.print(p1Display[i] + ", ");
            } else {
                System.out.print(p1Display[i]);
            }

        }
        System.out.print("), (");
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                System.out.print(p2Display[i] + ", ");
            } else {
                System.out.print(p2Display[i]);
            }

        }
        System.out.print(").\n");

    }

    public void mostCentral() {
        // add up all x values, take average
        // add up all y values, take average
        // measure closest distance
        int sumx = 0;
        int sumy = 0;

        for (int i = 0; i < points.length; i++) {
            sumx += points[i][0];
            sumy += points[i][1];
        }
        double avgX = (double) sumx / points.length;
        double avgY = (double) sumy / points.length;

        double[] p1 = {avgX, avgY};
        double[] p3 = {points[0][0], points[0][1]};
        // set initial distance
        double dist = distance(p1, p3);
        double[] displayP = p3;

        for (int i = 1; i < points.length; i++) {
            double[] p2 = {points[i][0], points[i][1]};
            if (distance(p1, p2) < dist) {
                dist = distance(p1, p2);
                displayP = p2;
            }

        }

        System.out.println("\nCentral point: (" + avgX + ", " + avgY + ")");
        System.out.print("Closest point: (");

        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                System.out.print(displayP[i] + ", ");
            } else {
                System.out.print(displayP[i]);
            }

        }
        System.out.print(").\n");

    }

}
