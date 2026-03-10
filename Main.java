import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Transaction transaction1 = new Transaction(new BigDecimal("300.00"), "deposit", LocalDate.of(2025, 3, 10));
        Transaction transaction2 = new Transaction(new BigDecimal("150.00"), "withdrawal", LocalDate.of(2025, 3, 11));
        Transaction[] transactions = {transaction1, transaction2};

        SavingsAccount savings = new SavingsAccount("Elene", new BigDecimal("8000.00"), transactions, new BigDecimal("4.5"));
        LoanAccount loan = new LoanAccount("Luka", new BigDecimal("0.00"), transactions, new BigDecimal("15000.00"));
        Account account = new Account("Avtandili", new BigDecimal("2000.00"), transactions);
        Account[] accounts = {savings, loan, account};

        Customer customer1 = new Customer("Avtandili Robakidze", "avtandilirobakidze@gmail.com", account);
        Customer customer2 = new Customer("Elene Luashvili", "elene@gmail.com", savings);
        Customer customer3 = new Customer("Luka Gabedava", "luka@gmail.com", loan);
        Customer[] customers = {customer1, customer2, customer3};

        Bank bank = new Bank("TBC Bank", "Tbilisi", "TBC001", customers, accounts);
        InvestmentBank investmentBank = new InvestmentBank("Bank of Georgia", "Tbilisi", "BOG001", customers, accounts, "Investments");
        RetailBank retailBank = new RetailBank("Liberty Bank", "Tbilisi", "LIB001", customers, accounts, 60);
        HedgeFund hedgeFund = new HedgeFund("Basis Bank", "Tbilisi", new BigDecimal("12000000.00"));
        InsuranceCompany insurance = new InsuranceCompany("GPI Holding", "Tbilisi", "Health");

        LoanService loanService = new LoanService();
        loanService.approveLoan(customer3, loan);

        System.out.println("Total institutions created: " + FinancialInstitution.getTotalInstitutions());
    }
}