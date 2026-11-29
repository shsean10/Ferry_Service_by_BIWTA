package SEAN_2412489.nonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class ComponentRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String componentId;
    private String name;
    private String ferryId;
    private LocalDate installDate;
    private int runningHours;
    private int expectedLife;
    private int remainingLife;
    private String condition;
    private LocalDate lastServiceDate;
    private LocalDate replacementDate;
    private String remarks;

    public ComponentRecord(String componentId, String name, String ferryId, LocalDate installDate,
                           int runningHours, int expectedLife, String condition,
                           LocalDate lastServiceDate, LocalDate replacementDate, String remarks) {
        this.componentId = componentId;
        this.name = name;
        this.ferryId = ferryId;
        this.installDate = installDate;
        this.runningHours = runningHours;
        this.expectedLife = expectedLife;
        this.remainingLife = Math.max(0, expectedLife - runningHours);
        this.condition = condition;
        this.lastServiceDate = lastServiceDate;
        this.replacementDate = replacementDate;
        this.remarks = remarks;
    }

    public String getComponentId() { return componentId; }
    public String getName() { return name; }
    public String getFerryId() { return ferryId; }
    public LocalDate getInstallDate() { return installDate; }
    public int getRunningHours() { return runningHours; }
    public void setRunningHours(int runningHours) {
        this.runningHours = runningHours;
        this.remainingLife = Math.max(0, this.expectedLife - runningHours);
    }
    public int getExpectedLife() { return expectedLife; }
    public int getRemainingLife() { return remainingLife; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public LocalDate getLastServiceDate() { return lastServiceDate; }
    public void setLastServiceDate(LocalDate lastServiceDate) { this.lastServiceDate = lastServiceDate; }
    public LocalDate getReplacementDate() { return replacementDate; }
    public void setReplacementDate(LocalDate replacementDate) { this.replacementDate = replacementDate; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
