import java.util.Scanner;
public class bank
{
    public static void main(String[] args)
    {
        Scanner r=new Scanner(System.in);
        int balance=100;
        int choice,deposit,withdraw;
        while(true)
        {
            System.out.println(" Banking System");
            System.out.println("1 Balance");
            System.out.println("2 Deposit");
            System.out.println("3 withdraw");
            System.out.println("4 Exit");
            System.out.println("Enter choice");
            choice=r.nextInt();
            switch(choice)
            {
                case 1:
                System.out.println(""+balance);
                break;

                case 2:
                System.out.println("enter amount to deposit");
                deposit=r.nextInt();
                balance=balance+deposit;
                System.out.println("deposit successfully");
                break;

                case 3:
                System.out.println("enter amount to withdraw");
                withdraw=r.nextInt();
                if(balance<withdraw)
                {
                         System.out.println("insufficent balance");
                }
                else
                {
                    balance=balance-withdraw;
                    System.out.println("withdraw successfully");
                }
                break;
                case 4:
                System.out.println("thank you visit by bank");
                System.exit(0);
                default:
                System.out.println("invalid choice");
            }
        }
    }
}