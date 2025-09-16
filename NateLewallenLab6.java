// completed Fall 2024
// basic operations on an existing file
package natelewallenlab6;

import java.io.*;
import java.util.Scanner;


public class NateLewallenLab6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the file name.");
        String filepath = input.nextLine();

        // File object for original file
        File file = new File(filepath);
        // new file to write to
        File newfile = new File("C:\\Users\\nlewa\\Documents\\FileIO\\newtext.txt");
        try {
            Scanner inputfile = new Scanner(file);
            FileWriter fWriter = new FileWriter(newfile);
            PrintWriter output = new PrintWriter(fWriter);

            
            System.out.println("Choose an item from the menu:");
            System.out.println("1. Count the number of words in the file.");
            System.out.println("2. Count the number of characters in the file");
            System.out.println("3. Remove all occurences of a word from the file");
            System.out.println("4. Replace all occurences of a word in the file with another word.");
            
            int choice = input.nextInt();
            // input validation
            while(choice > 4 || choice < 1) {
                System.out.println("Please enter an integer 1-4.");
                choice = input.nextInt();
            }
            
            // menu
            switch(choice) {
                case 1: 
                    System.out.println(wordCount(file, inputfile) + " words.");
                    break;
                    
                case 2:
                    System.out.println(charCount(file, inputfile) + " characters");
                    break;
                
                case 3:
                    removeWord(file, inputfile, input, fWriter, output);
                    System.out.println("All occurences removed.");
                    break;
                
                case 4:
                    replaceWord(file, inputfile, input, fWriter, output);
                    System.out.println("All occurences replaced.");
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not found.");
        } catch (Exception ex1) {
            System.out.println("File already exists.");
        }

    }

    public static int wordCount(File file, Scanner inputfile) {
        int count = 0;
        // if there is another line, divide into words
        while (inputfile.hasNextLine()) {
            String line = inputfile.nextLine();
            String[] words = line.split("\\s+");
            count += words.length;
        }
        inputfile.close();
        // return amount of words
        return count;
    }

    public static int charCount(File file, Scanner inputfile) {
        int count = 0;
        // if there is another line, add char amount to count
        while (inputfile.hasNextLine()) {
            String line = inputfile.nextLine();
            count += line.length();
        }
        inputfile.close();
        return count;

    }

    public static void removeWord(File file, Scanner inputfile, Scanner input, FileWriter fWriter, PrintWriter output) {
        System.out.println("What word would you like to remove?");
        String removeW = input.next();

        StringBuilder sb = new StringBuilder();

        // while another line
        while (inputfile.hasNextLine()) {
            String line = inputfile.nextLine();
            String[] words = line.split("\\s+");

            for (int i = 0; i < words.length; i++) {
                // if word is not the removed word, append to sb
                // removed word will not be added
                if (!words[i].equals(removeW)) {
                    sb.append(words[i] + " ");
                }
            }
            // space for each line
            sb.append("\n");
        }

        output.println(sb);
        output.close();

    }
    
    public static void replaceWord(File file, Scanner inputfile, Scanner input, FileWriter fWriter, PrintWriter output) {
        System.out.println("What word would you like to replace?");
        String removeW = input.next();
        System.out.println("What is the new word?");
        String newW = input.next();

        StringBuilder sb = new StringBuilder();

        // if another line
        while (inputfile.hasNextLine()) {
            String line = inputfile.nextLine();
            String[] words = line.split("\\s+");

            for (int i = 0; i < words.length; i++) {
                // if word is not the word to replace, add it
                if (!words[i].equals(removeW)) {
                    sb.append(words[i] + " ");
                }
                // if word is the word to replace, add new word
                else {
                    sb.append(newW + " ");
                }
            }
            // new space for each line
            sb.append("\n");
        }

        output.println(sb);
        output.close();

    }

}
