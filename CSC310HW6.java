// completed in Spring 2025
// uses a LinkedList to keep track of basic customer info
// sorts with insertion sort
// customer info can be inserted, viewed, deleted, and updated
package csc310hw6;

import java.util.Scanner;

public class CSC310HW6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkList customers = new LinkList();
        int idCount = 0; // increment customer ids

        // get initial number of customers
        System.out.println("Enter initial number of customers. ");
        int initialCustomers;
        while (true) {
            try {
                initialCustomers = input.nextInt();
                input.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Enter an integer.");
                input.nextLine();
            }
        }

        // insert amount of requested customers
        for (int i = 0; i < initialCustomers; i++) {
            insertInfo(input, customers, idCount++);
        }
        // Avoid skipping an id
        idCount--;

        boolean run = true;
        // main loop
        while (run) {
            System.out.println("1. Insert a new customer’s information");
            System.out.println("2. Fetch and output a customer’s information");
            System.out.println("3. Delete a customer’s information");
            System.out.println("4. Update a customer’s information");
            System.out.println("5. Output all customers' information in a sorted order");
            System.out.println("6. Exit program");

            int userChoice;
            // gather user choice
            while (true) {
                try {
                    userChoice = input.nextInt();
                    if (userChoice < 1 || userChoice > 6) {
                        throw new Exception("Enter a valid option.");
                    }
                    input.nextLine();
                    break;
                } catch (Exception e) {
                    System.out.println("Enter a valid option.");
                    input.nextLine();
                }
            }

            // run proper method for user choice
            switch (userChoice) {
                case 1:
                    insertInfo(input, customers, ++idCount);
                    break;
                case 2:
                    fetchInfo(input, customers);
                    break;
                case 3:
                    deleteInfo(input, customers);
                    break;
                case 4:
                    updateInfo(input, customers);
                    break;
                case 5:
                    displayList(customers);
                    break;
                case 6:
                    run = false;
            }
        }

    } // end main

    public static void insertInfo(Scanner input, LinkList customers, int count) {
        int i = count;
        String n;
        int o;
        // get new name
        System.out.println("Enter the new name (last name, first name): ");
        n = input.nextLine();

        // get new order num
        while (true) {
            try {
                System.out.println("Enter number of orders:");
                o = input.nextInt();
                input.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Enter an integer.");
                input.nextLine();
            }
        }
        customers.insertFirst(i, n, o);
        System.out.println("Operation complete.");


    }

    public static void fetchInfo(Scanner input, LinkList customers) {
        int id;
        System.out.println("Enter customer id");
        while (true) {
            try {
                id = input.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Enter an integer.");
                input.next();
            }
        }
        Link f = customers.find(id);
        // if found
        if (f != null) {
            System.out.println("Found customer.");
            f.displayLink();
        }
        // if not found
        else {
            System.out.println("Customer not in list.");
        }
    }

    public static void deleteInfo(Scanner input, LinkList customers) {
        int id;
        System.out.println("Enter customer id to delete");
        while (true) {
            try {
                id = input.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Enter an integer.");
                input.next();
            }
        }
        Link f = customers.find(id);
        // if found
        if (f != null) {
            // delete
            customers.delete(id);
            System.out.println("Operation complete");
        }
        // if not found
        else {
            System.out.println("Customer not in list.");
        }
    }

    public static void updateInfo(Scanner input, LinkList customers) {
        // get customer id
        int id;
        System.out.println("Enter customer id");
        while (true) {
            try {
                id = input.nextInt();
                input.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Enter an integer.");
                input.nextLine();
            }
        }
        Link f = customers.find(id);
        if (f != null) {
            System.out.println("Found customer");

            // get new name
            System.out.println("Enter the new name (last name, first name): ");
            f.name = input.nextLine();

            // get new order num
            while (true) {
                try {
                    System.out.println("Enter the new number of orders:");
                    f.orders = input.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Enter an integer.");
                    input.next();
                }
            }
            System.out.println("Operation complete. Updated customer: ");
            f.displayLink();

        } else {
            System.out.println("Customer not in list.");
        }
    }

    public static void displayList(LinkList customers) {
        // sort then display
        customers.insertionSort();
        customers.displayList();
    }


}

class Link {

    public int id;
    public String name;
    public int orders;          // data item
    public Link next;              // next link in list

    public Link(int i, String n, int o) {// constructor
        id = i;
        name = n;
        orders = o;
    }

    public void displayLink() {      // display ourself
        System.out.println("id " + id + ": " + name + " - number of orders: " + orders);
    }
}  // end class Link

class LinkList {

    private Link first;            // ref to first link on list
    private int id;
    private String name;
    private int orders;

    public LinkList() {              // constructor
        first = null;               // no links on list yet
    }

    public void insertFirst(int i, String n, int o) {                           // make new link
        Link newLink = new Link(i, n, o);
        newLink.next = first;       // it points to old first link
        first = newLink;            // now first points to this
    }

    public Link find(int key) {      // find link with given key
        Link current = first;              // start at 'first'
        while (current.id != key) {        // while no match,
            if (current.next == null)        // if end of list,
                return null;                 // didn't find it
            else                            // not end of list,
                current = current.next;      // go to next link
        }
        return current;                    // found it
    }

    public Link delete(int key) {    // delete link with given key
        Link current = first;              // search for link
        Link previous = first;
        while (current.id != key) {
            if (current.next == null)
                return null;                 // didn't find it
            else {
                previous = current;          // go to next link
                current = current.next;
            }
        }                               // found it
        if (current == first)               // if first link,
            first = first.next;             //    change first
        else                               // otherwise,
            previous.next = current.next;   //    bypass it
        return current;
    }

    public void displayList() {      // display the list
        Link current = first;       // start at beginning of list
        while (current != null) {      // until end of list,
            current.displayLink();   // print data
            current = current.next;  // move to next link
            System.out.println();
        }
        System.out.println("");
    }

    public void insertionSort() {
        // cant sort 0 or 1 object
        if (first == null || first.next == null) {
            return;
        }
        Link sorted = null; // first node in sorted
        Link current = first; // original list

        // while customer Links still exist
        while (current != null) {
            Link next = current.next; // store next Link
            int currentFirstChar = current.name.charAt(0);

            // Insert current Link into sorted
            // check if it should go at beginning if empty
            if (sorted == null) {
                current.next = sorted;
                sorted = current;
            }
            else {
                int checkChar = 0;
                int size = 0;
                // if first chars are equal, check others
                if (sorted.name.charAt(0) == currentFirstChar) {
                    // check how long loop can go
                    size = Math.min(sorted.name.length(), current.name.length());

                    for (int i = 1; i < size; i++) {
                        // if characters are different, use that for comparison
                        if (sorted.name.charAt(i) != current.name.charAt(i)) {
                            checkChar = i;
                            currentFirstChar = current.name.charAt(i);
                            break;
                        }
                    }
                }
                // check if it should go at the beginning for alphabetical order
                if (currentFirstChar < sorted.name.charAt(checkChar)) {
                    current.next = sorted;
                    sorted = current;
                    current = next;
                    continue;
                }
                Link temp = sorted;

                // while temp has a Link after, temp's first char should come first
                while (temp.next != null && temp.next.name.charAt(checkChar) < currentFirstChar) {
                    temp = temp.next;   // shift temp over to make room
                }
                // insert current after temp, since temp is the first one that current is not less than
                current.next = temp.next;   // current's next link is now temp's next link
                temp.next = current;    // temp's next Link is now current

            }
            current = next; // go to next Link
        }
        first = sorted; // first Link set to first in sorted
    }
}  // end class LinkList
