package model;

public class Production {

    private int productionId;
    private String productName;
    private int unitsProduced;

    public Production() {
    }

    public Production(int productionId,
                      String productName,
                      int unitsProduced) {

        this.productionId = productionId;
        this.productName = productName;
        this.unitsProduced = unitsProduced;
    }

    public int getProductionId() {
        return productionId;
    }

    public void setProductionId(int productionId) {
        this.productionId = productionId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getUnitsProduced() {
        return unitsProduced;
    }

    public void setUnitsProduced(int unitsProduced) {
        this.unitsProduced = unitsProduced;
    }
}