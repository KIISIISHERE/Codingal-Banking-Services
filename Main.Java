import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        double balance=1000;
        int choice;
        do{
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            choice=input.nextInt;
            if(choiice==1){
                System.out.print("Enter amount to deposit: ");
                double amount=input.nextDouble();
                balance=balance+amount;
            } else id (choice==2){
                System.out.println("Enter amount:");
                double amount=input.nextDouble();
                if (amount>balance){
                    System.out.println("Insufficient funds.");
                } else {
                    balance=balance-amount;
                }
            } else if (choice==3){
                System.out.println("Balance:"+balance)
            }
        }
    } while (choice!=4);
    System.out.println("Goodbye");
    input.close();
}