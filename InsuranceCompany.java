public class InsuranceCompany extends FinancialInstitution {
    private String insuranceType;

    public InsuranceCompany(String name, String location, String insuranceType) {
        super(name, location);
        this.insuranceType = insuranceType;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }
}
