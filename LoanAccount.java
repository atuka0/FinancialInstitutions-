import java.math.BigDecimal;

public class LoanAccount extends Account {
    private BigDecimal loanAmount;

    public LoanAccount(String owner, BigDecimal balance, Transaction[] transactions, BigDecimal loanAmount) {
        super(owner, balance, transactions);
        this.loanAmount = loanAmount;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }
}