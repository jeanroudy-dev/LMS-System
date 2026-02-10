/**
 * Jean Roudy Alexis
 * CEN - 3024C- 23585 - Software Development 1
 * February 8, 2026
 * LibrarySystem.java
 * This class manages the library system, including adding, removing, displaying patrons and loading from a file.
 */

import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;



public class LibrarySystem {
    private ArrayList<PatronLibrary> patronList;

    public LibrarySystem() {
        patronList = new ArrayList();
    }

    /**
     * method: addPatron
     * return: void
     * purpose: adds a new patron to the system if the Id is unique
     */

    public void addPatron(PatronLibrary patron) {
        for (PatronLibrary p : patronList) {
            if (p.getPatronId() == patron.getPatronId()) {
                System.out.println(patron.getPatronName() + " Id already exists");
                return;
            }
        }

        patronList.add(patron);
        System.out.println(patron.getPatronName() + " has been added");

    }

    /**
     * method: removePatron
     * parameters: int patronId
     * return: boolean
     * purpose: removes a patron by Id, returns true if removed, false if not found
     */

    public boolean removePatron(int patronId) {
        for (int i = 0; i < patronList.size(); i++) {
            if (patronList.get(i).getPatronId() == patronId) {
                patronList.remove(i);
                System.out.println("This Patron has been removed.");
                return true;
            }
        }
        System.out.println("The name you entered is not found.");
        return false;
    }

    public void displayPatron() {
        if (patronList.isEmpty()) {
            System.out.println("There is no record of patrons in the System.");
            return;
        }

        for (PatronLibrary p : patronList) {
            System.out.println(p);
        }
    }


    public void loadPatronFile(String filename) {
        try {
            Scanner patronScanner = new Scanner(new File(filename));
            while (patronScanner.hasNextLine()) {
                String line = patronScanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(" - ");
                if (parts.length != 4) continue;

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                String address = parts[2].trim();
                double fine = Double.parseDouble(parts[3].trim());

                if (fine < 0 || fine > 250) continue;

                addPatron(new PatronLibrary(id, name, address, fine));
            }
            patronScanner.close();
            System.out.println("New file of Patrons has been loaded.");
        } catch (Exception e) {
            System.out.println("Error! Can't load file: " + e.getMessage());
        }
    }
}

