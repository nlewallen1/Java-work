// completed Fall 2024
// add, subtract, change a time object

package natelewallenlab2;

import java.util.Scanner;

public class NateLewallenLab2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the initial time."); // set time using temp vars
        System.out.println("Hour: ");
        int tempH = input.nextInt();
        System.out.println("Minute: ");
        int tempM = input.nextInt();

        while (tempM > 59) { // input val
            System.out.println("Please enter a value less than 60: ");
            tempM = input.nextInt();
        }

        System.out.println("Second: ");
        int tempS = input.nextInt();

        while (tempS > 59) { // input val
            System.out.println("Please enter a value less than 60: ");
            tempS = input.nextInt();
        }

        Time t1 = new Time(tempH, tempM, tempS); // create time object, and t2 to be used
        Time t2 = new Time(0, 0, 0);

        System.out.println("Time entered: " + t1.toString());
        System.out.println("");

        boolean exit = false;

        while (!exit) {
            // main menu
            System.out.println("Main Menu");
            System.out.println("1: Add time");
            System.out.println("2: Subtract time");
            System.out.println("3: Display time");
            System.out.println("4: Change time");
            System.out.println("5: Exit");
            System.out.println("Enter a choice:");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter time to add."); // set each element
                    System.out.println("Hour:");
                    t2.setHour(input.nextInt());
                    System.out.println("Minute:");
                    t2.setMinute(input.nextInt());
                    while (t2.getMinute() > 59) {
                        System.out.println("Enter a value less than 60");
                        t2.setMinute(input.nextInt());
                    }
                    System.out.println("Second:");
                    t2.setSecond(input.nextInt());
                    while (t2.getSecond() > 59) {
                        System.out.println("Enter a value less than 60");
                        t2.setSecond(input.nextInt());
                    }

                    t1.addTime(t2); // add
                    System.out.println("New time: " + t1.toString()); // display new time

                    // reset t2 for loop
                    t2.setHour(0);
                    t2.setMinute(0);
                    t2.setSecond(0);
                    break;

                case 2:
                    System.out.println("Enter time to subtract.");
                    System.out.println("Hour:");
                    t2.setHour(input.nextInt());
                    System.out.println("Minute:");
                    t2.setMinute(input.nextInt());
                    while (t2.getMinute() > 59) {
                        System.out.println("Enter a value less than 60");
                        t2.setMinute(input.nextInt());
                    }
                    System.out.println("Second:");
                    t2.setSecond(input.nextInt());
                    while (t2.getSecond() > 59) {
                        System.out.println("Enter a value less than 60");
                        t2.setSecond(input.nextInt());
                    }

                    t1.subTime(t2); // subtract
                    System.out.println("New time: " + t1.toString());

                    // reset t2 for loop
                    t2.setHour(0);
                    t2.setMinute(0);
                    t2.setSecond(0);
                    break;

                case 3:
                    System.out.println("Current time: " + t1.toString());
                    break;

                case 4:
                    System.out.println("Change time.");
                    System.out.println("Hour: ");
                    t1.setHour(input.nextInt());
                    System.out.println("Minute: ");
                    t1.setMinute(input.nextInt());
                    while (t1.getMinute() > 59) {
                        System.out.println("Enter a value less than 60");
                        t1.setMinute(input.nextInt());
                    }
                    System.out.println("Second: ");
                    t1.setSecond(input.nextInt());
                    while (t1.getSecond() > 59) {
                        System.out.println("Enter a value less than 60");
                        t1.setSecond(input.nextInt());
                    }

                    System.out.println("New time: " + t1.toString());
                    break;

                case 5:
                    exit = true;

            }
        }
    }

}

class Time {

    // private data members: hours, minutes, seconds
    private int s;
    private int m;
    private int h;

    // Constructor(hours, minutes, seconds)
    public Time(int h, int m, int s) {
        this.s = s;
        this.m = m;
        this.h = h;
    }

    // set
    public void setSecond(int s) {
        this.s = s;
    }

    public void setMinute(int m) {
        this.m = m;
    }

    public void setHour(int h) {
        this.h = h;
    }

    //get 
    public int getSecond() {
        return s;
    }

    public int getMinute() {
        return m;
    }

    public int getHour() {
        return h;
    }

    public void addTime(Time t2) {
        s += t2.s;
        m += t2.m;
        h += t2.h;

        if (s > 59) {
            s -= 60;
            m += 1;
        }
        if (m > 59) {
            m -= 60;
            h += 1;
        }
    }

    public void subTime(Time t2) {
        s -= t2.s;
        m -= t2.m;
        h -= t2.h;

        if (s < 0) {
            s += 60;
            m -= 1;
        }
        if (m < 0) {
            m += 60;
            h -= 1;
        }
    }

    @Override
    public String toString() {
        return (h + " hours, " + m + " minutes, " + s + " seconds");
    }
}
