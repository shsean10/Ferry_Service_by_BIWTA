package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class HospitalAlert implements Serializable {
    private String alertId;
    private String hospitalName;
    private String terminalName;
    private int injuredCount;
    private LocalDate alertDate;
    private String status;

    public HospitalAlert(String alertId, String hospitalName, String terminalName,
                         int injuredCount, LocalDate alertDate, String status) {
        this.alertId = alertId;
        this.hospitalName = hospitalName;
        this.terminalName = terminalName;
        this.injuredCount = injuredCount;
        this.alertDate = alertDate;
        this.status = status;
    }

    public String getAlertId() { return alertId; }
    public void setAlertId(String alertId) { this.alertId = alertId; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public String getTerminalName() { return terminalName; }
    public void setTerminalName(String terminalName) { this.terminalName = terminalName; }

    public int getInjuredCount() { return injuredCount; }
    public void setInjuredCount(int injuredCount) { this.injuredCount = injuredCount; }

    public LocalDate getAlertDate() { return alertDate; }
    public void setAlertDate(LocalDate alertDate) { this.alertDate = alertDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}