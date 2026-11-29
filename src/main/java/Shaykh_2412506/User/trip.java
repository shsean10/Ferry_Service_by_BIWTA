package Shaykh_2412506.User;

import java.time.LocalDateTime;

public class trip {
    String tripId, ferryId, destination, berth, status;
    LocalDateTime departureDate, departureTime;

    public trip(String berth, LocalDateTime departureDate, LocalDateTime departureTime, String destination, String ferryId, String tripId, String status) {
        this.berth = berth;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.destination = destination;
        this.ferryId = ferryId;
        this.tripId = tripId;
        this.status = status;
    }

    public String getBerth() {
        return berth;
    }

    public void setBerth(String berth) {
        this.berth = berth;
    }

    public String getTripId() {
        return tripId;
    }

    public void setTripId(String tripId) {
        this.tripId = tripId;
    }

    public String getFerryId() {
        return ferryId;
    }

    public void setFerryId(String ferryId) {
        this.ferryId = ferryId;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDateTime departureDate) {
        this.departureDate = departureDate;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    @Override
    public String toString() {
        return "trip{" +
                "tripId='" + tripId + '\'' +
                ", ferryId='" + ferryId + '\'' +
                ", destination='" + destination + '\'' +
                ", berth='" + berth + '\'' +
                ", status='" + status + '\'' +
                ", departureDate=" + departureDate +
                ", departureTime=" + departureTime +
                '}';
    }
}
