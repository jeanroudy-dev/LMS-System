/**
 * Jean Roudy Alexis
 * CEN - 3024C- 23585 - Software Development 1
 * February 8, 2026
 * Main.java
 * This class runs the Library Management System and handles user interaction through the console.
 */

import java.util.Scanner;

public class Main {
    private static LibrarySystem librarySystem = new LibrarySystem();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter the path to the file: ");
        String filename = scanner.nextLine();
        librarySystem.loadPatronFile(filename);


        librarySystem.displayPatron();

        boolean running = true;

        while (running) {
            displayMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    userAddPatron();
                    librarySystem.displayPatron();
                    break;
                case 2:
                    removePatron();
                    librarySystem.displayPatron();
                    break;
                case 3:
                    librarySystem.displayPatron();
                    break;
                case 4:
                    running = false;
                    System.out.println("System is closed");
                    break;
                default:
                    System.out.println("You entetered an invalid choice");
            }
        }
    }

    /**
     * method: displayMenu
     * return: void
     * purpose: prints the console menu options for the user
     */


    public static void displayMenu() {
        System.out.println("\nLibrary System Menu:");
        System.out.println("1. Add new Patron");
        System.out.println("2. Remove a Patron");
        System.out.println("3. Display all records of Patrons");
        System.out.println("4. Close the system");
        System.out.print("Please enter your choice: ");
    }

    /**
     * method: getUserChoice
     * parameters: none
     * return: int
     * purpose: gets and returns a valid menu choice from the user
     */


    public static int getUserChoice() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Enter a number from the menu: ");
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }


    private static void userAddPatron() {
        System.out.print("Enter the Patron 7-digit Id number: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the name of the Patron: ");
        String name = scanner.nextLine();

        System.out.print("Enter the address of the Patron: ");
        String address = scanner.nextLine();

        System.out.print("Enter the fine amount from 0 to 250: ");
        double fine = scanner.nextDouble();
        scanner.nextLine();

        if (fine < 0 || fine > 250) {
            System.out.println("The fine amount you entered is invalid.");
            return;
        }

        PatronLibrary p = new PatronLibrary(id, name, address, fine);
        librarySystem.addPatron(p);
    }

    // Remove a patron by ID
    private static void removePatron() {
        System.out.print("Enter the Id number of the Patron you want to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        librarySystem.removePatron(id);
    }
}