// completed fall 2024
// creates 3 shapes using nested for loops
package natelewallenlab1;

import java.util.Scanner;
class NateLewallenLab1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        // *2345*
        // 1*34*6
        // 12**56
        System.out.print("Enter height:");
        int height = input.nextInt();
        // content is *2 of height
        // height * 2 - i + 1

        // V shape 
        for (int i = 1; i <= height; i++) {
            int width = height * 2 - i + 1;

            for (int j = 1; j <= height * 2; j++) {
                if (j == i || j == width) {
                    System.out.print("*");

                } else {

                    System.out.print(" ");
                }
            }
            System.out.println("");
        }

        System.out.println("");
        // Triangle shape
        // content is height*2-1
        // ending point: content-i+1
        // starting pont: ending point - i + 1
        for (int i = 1; i <= height; i++) { // control height
            int width = height * 2 - 1; // calcute width, starting and ending points
            int ep = width - i + 1;
            int sp = ep - i + 1;
            for (int j = 1; j <= width; j++) { // for each space in row to width
                if (j >= sp && j <= ep) { // from starting point to ending point
                    System.out.print("*");
                } else { // if not inside starting and ending point
                    System.out.print(" ");
                }
            }
            System.out.println("");
        }

        System.out.println("");
        // Parallelogram 
        // content is height*2-1
        // starting point: i
        // ending point: sp + h - 1
        for (int i = 1; i <= height; i++) { // control height
            int width = height * 2 - 1;
            int sp = i;
            int ep = sp + height - 1;

            for (int j = 1; j <= width; j++) { // for each space to width
                if (j >= sp && j <= ep) { // if between sp and ep
                    System.out.print("*");
                } else { // if not between
                    System.out.print(" ");
                }

            }
            System.out.println("");

        }
        
    }

}
