package Interface;

public interface payments extends ExternalPayments {
    public void cash_Payments(double amount);
    public void UPI_Payments(double amount);
    public void card_Payment(double amount);
}
