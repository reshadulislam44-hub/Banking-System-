

import java.util.Scanner;
class system{
    private String name;
    private String id ;
    private int balance;

    system(String name,String id,int balance){
        this.name=name;
        this.id=id;
        this.balance=balance;
    }
    public String getName(){
        return name;

    }
    public String getid(){
        return id;

    }
    public int getbalance(){
        return balance;
    }

     void balance (int balance){
        this.balance+=balance;
     }
     void withdraw(int with ) {
         if (balance >= with) {
             this.balance -= with;
         }
     }
}


public class banking {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        system s = new system("Reshad","0123",500);
        while (true) {
            System.out.println("1. deposit");
            System.out.println("2. withdraw");
            System.out.println("3.exit");

            System.out.println("Enter your choice");
            int choice = input.nextInt();
            if (choice==1) {
            int deposit=input.nextInt();
            s.balance (deposit);
                System.out.println("successfully deposit");
                System.out.println("balance :"+s.getbalance());

            }
            if(choice==2){
                int withdraw=input.nextInt();
                s.withdraw(withdraw);
                System.out.println("successfully withdraw");
                System.out.println("balance :"+s.getbalance());
            }
            if(choice==3){
                break;
            }
        }


        }



    }

