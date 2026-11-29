package com.example.ferry_service_by_biwta.Sameer2411709;

import java.io.Serializable;
import java.time.LocalDate;

public class WarningAlarm implements Serializable {
    private String alarmId;
    private String riverZone;
    private String signalLevel;
    private String message;
    private LocalDate broadcastDate;

    public WarningAlarm(String alarmId, String riverZone, String signalLevel,
                        String message, LocalDate broadcastDate) {
        this.alarmId = alarmId;
        this.riverZone = riverZone;
        this.signalLevel = signalLevel;
        this.message = message;
        this.broadcastDate = broadcastDate;
    }

    public String getAlarmId() { return alarmId; }
    public void setAlarmId(String alarmId) { this.alarmId = alarmId; }

    public String getRiverZone() { return riverZone; }
    public void setRiverZone(String riverZone) { this.riverZone = riverZone; }

    public String getSignalLevel() { return signalLevel; }
    public void setSignalLevel(String signalLevel) { this.signalLevel = signalLevel; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDate getBroadcastDate() { return broadcastDate; }
    public void setBroadcastDate(LocalDate broadcastDate) { this.broadcastDate = broadcastDate; }
}