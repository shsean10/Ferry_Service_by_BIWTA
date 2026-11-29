package SEAN_2412489.nonUser;

public class RepairEstimateItem {
    private String partCode;
    private String partName;
    private int quantity;
    private double unitPrice;
    private double subtotal;

    public RepairEstimateItem(String partCode, String partName, int quantity, double unitPrice) {
        this.partCode = partCode;
        this.partName = partName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = quantity * unitPrice;
    }

    public String getPartCode() { return partCode; }
    public String getPartName() { return partName; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getSubtotal() { return subtotal; }
}
