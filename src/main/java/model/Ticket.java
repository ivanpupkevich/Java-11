package model;

public class Ticket {
    private int id;
    private int wagonId;
    private int wagonNumber;
    private int seatNumber;
    private boolean isChild;
    private boolean includesLuggage;
    private double finalPrice;
    private String passengerName;
    private String purchasedAt;
    private int purchasedBy;
    private String purchasedByName;

    public Ticket() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getWagonId() { return wagonId; }
    public void setWagonId(int wagonId) { this.wagonId = wagonId; }

    public int getWagonNumber() { return wagonNumber; }
    public void setWagonNumber(int wagonNumber) { this.wagonNumber = wagonNumber; }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    public boolean isChild() { return isChild; }
    public void setChild(boolean child) { isChild = child; }

    public boolean isIncludesLuggage() { return includesLuggage; }
    public void setIncludesLuggage(boolean includesLuggage) { this.includesLuggage = includesLuggage; }

    public double getFinalPrice() { return finalPrice; }
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getPurchasedAt() { return purchasedAt; }
    public void setPurchasedAt(String purchasedAt) { this.purchasedAt = purchasedAt; }

    public int getPurchasedBy() { return purchasedBy; }
    public void setPurchasedBy(int purchasedBy) { this.purchasedBy = purchasedBy; }

    public String getPurchasedByName() { return purchasedByName; }
    public void setPurchasedByName(String purchasedByName) { this.purchasedByName = purchasedByName; }

    public String getTypeDisplay() {
        if (isChild) return "Детский";
        if (includesLuggage) return "С багажом";
        return "Обычный";
    }
}