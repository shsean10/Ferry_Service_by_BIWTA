package Shaykh_2412506.User;

public class manifest {
    String passengerCount, vehicleCount, WeightCount;

    public manifest(String passengerCount, String vehicleCount, String weightCount) {
        this.passengerCount = passengerCount;
        this.vehicleCount = vehicleCount;
        WeightCount = weightCount;
    }

    public String getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(String passengerCount) {
        this.passengerCount = passengerCount;
    }

    public String getVehicleCount() {
        return vehicleCount;
    }

    public void setVehicleCount(String vehicleCount) {
        this.vehicleCount = vehicleCount;
    }

    public String getWeightCount() {
        return WeightCount;
    }

    public void setWeightCount(String weightCount) {
        WeightCount = weightCount;
    }

    @Override
    public String toString() {
        return "manifest{" +
                "passengerCount='" + passengerCount + '\'' +
                ", vehicleCount='" + vehicleCount + '\'' +
                ", WeightCount='" + WeightCount + '\'' +
                '}';
    }
}
