public class Customer {
    private String customerName;
    private String customerEmail;
    private Account account;

    public Customer(String customerName, String customerEmail, Account account) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.account = account;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
}