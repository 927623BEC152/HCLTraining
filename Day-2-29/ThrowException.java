import java.util.*;
class Mina {
    private int balance;

    public Mina(int balance){
        this.balance=balance;
    }
    public void pay(int amount) throws InsufficientAmountException{
        if(amount<0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        if(amount > balance){
            throw new InsufficientAmountException("Amount should be greater than balance");
        }
        balance-=amount;
    }
}
class InsufficientAmountException extends Exception{
    public InsufficientAmountException(String message){
        super(message);
    }
}
public class ThrowException{
    public static void main(String[] args) {
        Mina mina=new Mina(1000);
        try {
            mina.pay(1500);
        } catch (InsufficientAmountException e) {
            System.out.println(e.getMessage());
        }
    }
}
