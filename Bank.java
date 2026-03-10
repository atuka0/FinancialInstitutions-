public class Bank extends FinancialInstitution {
    private String bankCode;
    private Customer[] customers;
    private Account[] accounts;

    public Bank(String name, String location, String bankCode, Customer[] customers, Account[] accounts) {
        super(name, location);
        this.bankCode = bankCode;
        this.customers = customers;
        this.accounts = accounts;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public Customer[] getCustomers() {
        return customers;
    }

    public void setCustomers(Customer[] customers) {
        this.customers = customers;
    }

    public Account[] getAccounts() {
        return accounts;
    }

    public void setAccounts(Account[] accounts) {
        this.accounts = accounts;
    }
}
