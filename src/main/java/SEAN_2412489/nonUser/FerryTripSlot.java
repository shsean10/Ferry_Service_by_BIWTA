package SEAN_2412489.nonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class FerryTripSlot implements Serializable {
    private static final long serialVersionUID = 1L;

    private String tripId;
    private String ferryId;
    private String ferryName;
    private String departureGhat;
    private String destinationGhat;
    private LocalDate travelDate;
    private String departureTime;
    private int remainingCarSlots;
    private int remainingBusSlots;
    private int remainingTruckSlots;
    private int vehiclesWaiting;
    private int estWaitingMinutes;
    private double baseFareCar;
    private double baseFareBus;
    private double baseFareTruck;
    private boolean loadingClosed;

    public FerryTripSlot(String tripId, String ferryId, String ferryName, String departureGhat,
                         String destinationGhat, LocalDate travelDate, String departureTime,
                         int remainingCarSlots, int remainingBusSlots, int remainingTruckSlots,
                         int vehiclesWaiting, int estWaitingMinutes,
                         double baseFareCar, double baseFareBus, double baseFareTruck, boolean loadingClosed) {
        this.tripId = tripId;
        this.ferryId = ferryId;
        this.ferryName = ferryName;
        this.departureGhat = departureGhat;
        this.destinationGhat = destinationGhat;
        this.travelDate = travelDate;
        this.departureTime = departureTime;
        this.remainingCarSlots = remainingCarSlots;
        this.remainingBusSlots = remainingBusSlots;
        this.remainingTruckSlots = remainingTruckSlots;
        this.vehiclesWaiting = vehiclesWaiting;
        this.estWaitingMinutes = estWaitingMinutes;
        this.baseFareCar = baseFareCar;
        this.baseFareBus = baseFareBus;
        this.baseFareTruck = baseFareTruck;
        this.loadingClosed = loadingClosed;
    }

    public String getTripId() { return tripId; }
    public String getFerryId() { return ferryId; }
    public String getFerryName() { return ferryName; }
    public String getDepartureGhat() { return departureGhat; }
    public String getDestinationGhat() { return destinationGhat; }
    public LocalDate getTravelDate() { return travelDate; }
    public String getDepartureTime() { return departureTime; }
    public int getRemainingCarSlots() { return remainingCarSlots; }
    public int getRemainingBusSlots() { return remainingBusSlots; }
    public int getRemainingTruckSlots() { return remainingTruckSlots; }
    public int getVehiclesWaiting() { return vehiclesWaiting; }
    public int getEstWaitingMinutes() { return estWaitingMinutes; }
    public String getEstWaitingDisplay() { return estWaitingMinutes + " mins"; }
    public double getBaseFareCar() { return baseFareCar; }
    public double getBaseFareBus() { return baseFareBus; }
    public double getBaseFareTruck() { return baseFareTruck; }
    public boolean isLoadingClosed() { return loadingClosed; }

    public int getRemainingSlotsForCategory(String category) {
        if ("Bus".equalsIgnoreCase(category)) return remainingBusSlots;
        if ("Truck".equalsIgnoreCase(category)) return remainingTruckSlots;
        return remainingCarSlots;
    }

    public void decrementSlot(String category) {
        if ("Bus".equalsIgnoreCase(category) && remainingBusSlots > 0) remainingBusSlots--;
        else if ("Truck".equalsIgnoreCase(category) && remainingTruckSlots > 0) remainingTruckSlots--;
        else if (remainingCarSlots > 0) remainingCarSlots--;
    }

    public void incrementSlot(String category) {
        if ("Bus".equalsIgnoreCase(category)) remainingBusSlots++;
        else if ("Truck".equalsIgnoreCase(category)) remainingTruckSlots++;
        else remainingCarSlots++;
    }

    public double getFareForCategory(String category) {
        if ("Bus".equalsIgnoreCase(category)) return baseFareBus;
        if ("Truck".equalsIgnoreCase(category)) return baseFareTruck;
        return baseFareCar;
    }
}
