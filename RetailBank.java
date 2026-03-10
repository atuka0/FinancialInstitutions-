public class RetailBank extends Bank {
    private int numberOfBranches;

    public RetailBank(String name, String location, String bankCode, Customer[] customers, Account[] accounts, int numberOfBranches) {
        super(name, location, bankCode, customers, accounts);
        this.numberOfBranches = numberOfBranches;
    }

    public int getNumberOfBranches() {
        return numberOfBranches;
    }

    public void setNumberOfBranches(int numberOfBranches) {
        this.numberOfBranches = numberOfBranches;
    }
}