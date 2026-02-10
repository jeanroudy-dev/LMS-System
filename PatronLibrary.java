/**
 * Jean Roudy Alexis
 * CEN - 3024C- 23585 - Software Development 1
 * February 8, 2026
 * PatronLibrary.java
 * This class represents a single library patron with an Id, name, address, and fine amount.
 */

public class PatronLibrary {
    private int patronId;
    private String patronName;
    private String patronAddress;
    private double fineAmount;

    public PatronLibrary(int patronId, String patronName, String patronAddress, double fineAmount) {
        this.patronId = patronId;
        this.patronName = patronName;
        this.patronAddress = patronAddress;
        this.fineAmount = fineAmount;
    }
    public int getPatronId() {
        return patronId;
    }
    public void setPatronId(int patronId) {
        this.patronId = patronId;
    }
    public String getPatronName() {
        return patronName;
    }
    public String getPatronAddress() {
        return patronAddress;
    }
    public double getFineAmount() {
        return fineAmount;
    }
    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    @Override
    public String toString() {
        return patronId + "-" + patronName + "-" + patronAddress + "-" + fineAmount;
    }
}
