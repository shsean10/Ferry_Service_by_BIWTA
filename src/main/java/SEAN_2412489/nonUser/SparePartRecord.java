package SEAN_2412489.nonUser;

import java.io.Serializable;

public class SparePartRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String partCode;
    private String partName;
    private String compatibleTarget;
    private int quantityInStock;
    private int minimumLevel;
    private double unitPrice;
    private String supplier;

    public SparePartRecord(String partCode, String partName, String compatibleTarget,
                           int quantityInStock, int minimumLevel, double unitPrice, String supplier) {
        this.partCode = partCode;
        this.partName = partName;
        this.compatibleTarget = compatibleTarget;
        this.quantityInStock = quantityInStock;
        this.minimumLevel = minimumLevel;
        this.unitPrice = unitPrice;
        this.supplier = supplier;
    }

    public String getPartCode() { return partCode; }
    public String getPartName() { return partName; }
    public void setPartName(String partName) { this.partName = partName; }
    public String getCompatibleTarget() { return compatibleTarget; }
    public void setCompatibleTarget(String compatibleTarget) { this.compatibleTarget = compatibleTarget; }
    public int getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(int quantityInStock) { this.quantityInStock = quantityInStock; }
    public int getMinimumLevel() { return minimumLevel; }
    public void setMinimumLevel(int minimumLevel) { this.minimumLevel = minimumLevel; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    @Override
    public String toString() {
        return partCode + " - " + partName;
    }
}
