package SEAN_2412489.nonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class DriverBookingRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String bookingId;
    private String driverId;
    private String departureGhat;
    private String destinationGhat;
    private LocalDate travelDate;
    private String ferryId;
    private String ferryName;
    private String departureTime;
    private String vehicleCategory;
    private String licensePlate;
    private double tollPaid;
    private boolean paymentCompleted;
    private String status;
    private String priorityStatus;
    private String emergencyType;
    private String referenceNumber;
    private String remarks;
    private String deck;
    private String lane;
    private String slotNumber;
    private boolean parkingConfirmed;
    private String passId;

    public DriverBookingRecord(String bookingId, String driverId, String departureGhat, String destinationGhat,
                               LocalDate travelDate, String ferryId, String ferryName, String departureTime,
                               String vehicleCategory, String licensePlate, double tollPaid,
                               boolean paymentCompleted, String status, String priorityStatus) {
        this.bookingId = bookingId;
        this.driverId = driverId;
        this.departureGhat = departureGhat;
        this.destinationGhat = destinationGhat;
        this.travelDate = travelDate;
        this.ferryId = ferryId;
        this.ferryName = ferryName;
        this.departureTime = departureTime;
        this.vehicleCategory = vehicleCategory;
        this.licensePlate = licensePlate;
        this.tollPaid = tollPaid;
        this.paymentCompleted = paymentCompleted;
        this.status = status;
        this.priorityStatus = priorityStatus;
    }

    public String getBookingId() { return bookingId; }
    public String getDriverId() { return driverId; }
    public String getDepartureGhat() { return departureGhat; }
    public String getDestinationGhat() { return destinationGhat; }
    public String getRoute() { return departureGhat + " -> " + destinationGhat; }
    public LocalDate getTravelDate() { return travelDate; }
    public String getFerryId() { return ferryId; }
    public String getFerryName() { return ferryName; }
    public String getDepartureTime() { return departureTime; }
    public String getVehicleCategory() { return vehicleCategory; }
    public String getLicensePlate() { return licensePlate; }
    public double getTollPaid() { return tollPaid; }
    public boolean isPaymentCompleted() { return paymentCompleted; }
    public void setPaymentCompleted(boolean paymentCompleted) { this.paymentCompleted = paymentCompleted; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPriorityStatus() { return priorityStatus; }
    public void setPriorityStatus(String priorityStatus) { this.priorityStatus = priorityStatus; }
    public String getEmergencyType() { return emergencyType; }
    public void setEmergencyType(String emergencyType) { this.emergencyType = emergencyType; }
    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public String getDeck() { return deck; }
    public void setDeck(String deck) { this.deck = deck; }
    public String getLane() { return lane; }
    public void setLane(String lane) { this.lane = lane; }
    public String getSlotNumber() { return slotNumber; }
    public void setSlotNumber(String slotNumber) { this.slotNumber = slotNumber; }
    public boolean isParkingConfirmed() { return parkingConfirmed; }
    public void setParkingConfirmed(boolean parkingConfirmed) { this.parkingConfirmed = parkingConfirmed; }
    public String getPassId() { return passId; }
    public void setPassId(String passId) { this.passId = passId; }
}
