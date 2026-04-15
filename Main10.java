// Create an interface Payment with methods and implement in CreditCard and UPI.

interface Payment{

    void debit();
    void credit();
}

class CreditCard implements Payment{
    public void debit(){
        System.out.println("Cash is Debited");
    }
    public void credit(){
        System.out.println("Cash is Credited");
    }
}
class UPI implements Payment{
    public void debit(){
        System.out.println("Money is Debited");
    }
    public void credit(){
        System.out.println("Money is Credited");
    }

}

public class Main10{
    public static void main(String[] args){
        CreditCard c = new CreditCard();
        c.debit();
        c.credit();
        UPI u = new UPI();
        u.debit();
        u.credit();
    }
}