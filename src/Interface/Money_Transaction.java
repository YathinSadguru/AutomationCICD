package Interface;

public class Money_Transaction implements payments {

    @Override
    public void cash_Payments(double amount) {
        System.out.println("paid"+ amount + "using cash");
    }

    @Override
    public void UPI_Payments(double amount) {
        System.out.println("paid"+ amount + "using UPI");

    }

    @Override
    public void card_Payment(double amount) {
        System.out.println("paid "+ amount + " using Card");

    }
    @Override
    public void Banking(double amount) {
        System.out.println("Paid "+ amount + " using Banking");

    }
    public static  void main(String args[]){
        payments cash = new Money_Transaction();
        cash.card_Payment(500);
        cash.Banking(7000);

    }


}
