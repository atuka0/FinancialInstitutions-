import java.math.BigDecimal;

public class HedgeFund extends FinancialInstitution {
    private BigDecimal totalAssets;

    public HedgeFund(String name, String location, BigDecimal totalAssets) {
        super(name, location);
        this.totalAssets = totalAssets;
    }

    public BigDecimal getTotalAssets() {
        return totalAssets;
    }

    public void setTotalAssets(BigDecimal totalAssets) {
        this.totalAssets = totalAssets;
    }
}