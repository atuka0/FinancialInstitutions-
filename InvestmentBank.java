public class InvestmentBank extends Bank {
    private String specialization;

    public InvestmentBank(String name, String location, String bankCode, Customer[] customers, Account[] accounts, String specialization) {
        super(name, location, bankCode, customers, accounts);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
