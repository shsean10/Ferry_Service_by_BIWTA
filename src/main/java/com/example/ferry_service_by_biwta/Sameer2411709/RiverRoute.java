package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;

public class RiverRoute implements Serializable {
    private String routeId;
    private String originTerminal;
    private String destinationTerminal;
    private double distanceKm;
    private String approvalStatus;

    public RiverRoute(String routeId, String originTerminal, String destinationTerminal,
                      double distanceKm, String approvalStatus) {
        this.routeId = routeId;
        this.originTerminal = originTerminal;
        this.destinationTerminal = destinationTerminal;
        this.distanceKm = distanceKm;
        this.approvalStatus = approvalStatus;
    }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public String getOriginTerminal() { return originTerminal; }
    public void setOriginTerminal(String originTerminal) { this.originTerminal = originTerminal; }

    public String getDestinationTerminal() { return destinationTerminal; }
    public void setDestinationTerminal(String destinationTerminal) { this.destinationTerminal = destinationTerminal; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }

    public String getApprovalStatus() { return approvalStatus; }
    public void setApprovalStatus(String approvalStatus) { this.approvalStatus = approvalStatus; }
}