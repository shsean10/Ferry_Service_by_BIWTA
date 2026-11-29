package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class DamageAssessment implements Serializable {
    private String assessmentId;
    private String ferryId;
    private String damageSeverity;
    private double estimatedLoss;
    private String remarks;
    private LocalDate assessmentDate;

    public DamageAssessment(String assessmentId, String ferryId, String damageSeverity,
                            double estimatedLoss, String remarks, LocalDate assessmentDate) {
        this.assessmentId = assessmentId;
        this.ferryId = ferryId;
        this.damageSeverity = damageSeverity;
        this.estimatedLoss = estimatedLoss;
        this.remarks = remarks;
        this.assessmentDate = assessmentDate;
    }

    public String getAssessmentId() { return assessmentId; }
    public void setAssessmentId(String assessmentId) { this.assessmentId = assessmentId; }

    public String getFerryId() { return ferryId; }
    public void setFerryId(String ferryId) { this.ferryId = ferryId; }

    public String getDamageSeverity() { return damageSeverity; }
    public void setDamageSeverity(String damageSeverity) { this.damageSeverity = damageSeverity; }

    public double getEstimatedLoss() { return estimatedLoss; }
    public void setEstimatedLoss(double estimatedLoss) { this.estimatedLoss = estimatedLoss; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public LocalDate getAssessmentDate() { return assessmentDate; }
    public void setAssessmentDate(LocalDate assessmentDate) { this.assessmentDate = assessmentDate; }
}