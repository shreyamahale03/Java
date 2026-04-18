import java.util.Scanner;
class recharge{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the mobno: ");
        long mobno = sc.nextLong();
        System.out.println("Enter the amount :");
        int amount = sc.nextInt();
       
        
        String validity = "";
        
       
        switch (amount) {
            case 199:
                if(amount == 199)
                    validity = "28 days";
                break;
            case 399:
                if(amount == 399)
                    validity = "56 days";
                    break;
            case 599:
                if (amount == 599) 
                    validity = "84 days";
                    break;
            default:
                break;

                    
                }
        System.out.println("\nRecharge Successful!");
        System.out.println("Mobile Number: " + mobno);
        System.out.println("Plan: Rs." + amount);
        System.out.println("Validity: " + validity);
        

        }

        

    }
