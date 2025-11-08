import java.util.*;

class bankaccount {
    private double account_number = 773737474;
    private int balance = 500;
    private String name = "Aayush";

    public String getname() {
        return name;
    }

    public void setName(String x) {
        this.name = x;
    }

    public void withdraw() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount to be withdrawn");
        int amount = sc.nextInt();

        if (amount > balance) {
            System.out.println("insufficient balance\n" + (amount - balance));
        } else if (amount <= balance) {
            System.out.println("Withdrawn successful\n" + "Remaining Balance" + (balance - amount));
        }
    }
}

public class oops {
    public static void main(String[] args) {
        bankaccount b1 = new bankaccount();
        b1.setName("Aayush");
        System.out.println(b1.getname());
        b1.withdraw();
    }
}
