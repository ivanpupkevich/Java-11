package model;

public class Wagon {
    private int id;
    private int number;
    private String type;
    private int seats;
    private int freeSeats;
    private String conductorName;
    private boolean isNonSmoking;
    private double basePrice;
    private double totalRevenue;

    public Wagon() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    public int getFreeSeats() { return freeSeats; }
    public void setFreeSeats(int freeSeats) { this.freeSeats = freeSeats; }

    public String getConductorName() { return conductorName; }
    public void setConductorName(String conductorName) { this.conductorName = conductorName; }

    public boolean isNonSmoking() { return isNonSmoking; }
    public void setNonSmoking(boolean nonSmoking) { isNonSmoking = nonSmoking; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }

    public double getPriceWithSmoking() {
        if (!isNonSmoking) {
            return basePrice * 1.25;
        }
        return basePrice;
    }

    public int getSoldSeats() {
        return seats - freeSeats;
    }

    public String getTypeDisplay() {
        switch (type) {
            case "coupe": return "Купе";
            case "platskart": return "Плацкарт";
            case "common": return "Общий";
            default: return type;
        }
    }
}