package Shaykh_2412506.User;

public class vehicle {
    String vehicleType, plateNo, priorityRank;

    public vehicle(String vehicleType, String plateNo, String priorityRank) {
        this.vehicleType = vehicleType;
        this.plateNo = plateNo;
        this.priorityRank = priorityRank;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getPlateNo() {
        return plateNo;
    }

    public void setPlateNo(String plateNo) {
        this.plateNo = plateNo;
    }

    public String getPriorityRank() {
        return priorityRank;
    }

    public void setPriorityRank(String priorityRank) {
        this.priorityRank = priorityRank;
    }

    @Override
    public String toString() {
        return "vehicle{" +
                "vehicleType='" + vehicleType + '\'' +
                ", plateNo='" + plateNo + '\'' +
                ", priorityRank='" + priorityRank + '\'' +
                '}';
    }
}
