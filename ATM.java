import java.util.Scanner;

class ATM{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        double balance=1000;
        int ch;

        do{

        System.out.println("1. Check Bank Balance:\n");
        System.out.println("2. Enter the amount you want to deposit:\n");
        System.out.println("3. Enter the amount you want to withdraw:\n");
        System.out.println("Exit.");


        System.out.println("Enter the choice:");
        ch=sc.nextInt();
        switch (ch) {
            case 1:
                System.out.println("Current Balance: "+balance);
                break;
            
            case 2:
                System.out.println("Enter the amount you want to deposit:");
                double deposit=sc.nextDouble();
                balance+=deposit;
                
                System.out.println("Amount deposited Successfully");
                System.out.println("Remaining Balance: "+balance);

            case 3:
                System.out.println("Enter the amount you want to withdraw:");
                double withdraw=sc.nextDouble();
                if(withdraw <= balance){
                balance-=withdraw;
                
                System.out.println("Amount withdraw Successfully");
                System.out.println("Remaining Balance: "+balance);
                }else{
                    System.out.println("Insufficient Balance!");
                }
            case 4:
                System.out.println("Exit !");
            default:
                break;
        }
        
        }while (ch!=4) ;

        sc.close();


    }
}
