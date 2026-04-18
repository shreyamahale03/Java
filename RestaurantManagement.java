import java.util.Scanner;

class RestaurantManagement{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    

    String items[] =new String[3];
    double price[] = new double[3];

    for(int i=0;i<3;i++){
        System.out.println("Enter the name of the item: "+(i+1)+":");
        items[i] =sc.nextLine();

        System.out.println("Enter the price of an item :"+(i+1)+ ":");
        price[i] = sc.nextDouble();
        sc.nextLine();

    }

    double totalBill = 0;
    char choice;

    System.out.println("\n------ Welcome to Our Restaurant ------");
    do{
        System.out.println("\nFood Menu");
        System.out.println("----------------------");
        System.out.printf("%-5s %-15s %10s\n", "No.", "Item", "Price");
        System.out.println("-------------------------------");

        for(int i =0 ;i<3; i++){
            System.out.printf("%-5d %-15s %10.2f\n", i + 1, items[i], price[i]);
        }
        
        System.out.println("----------------------");
        System.out.println("Enter the item no. you want to order: (1-"+ 10 +")");
        int itemNo = sc.nextInt();

        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();

        switch (itemNo) {
            case 1:totalBill += price[0]*quantity; break;
            case 2:totalBill += price[1]*quantity; break;
            case 3:totalBill += price[2]*quantity; break;
            case 4:totalBill += price[3]*quantity; break;
            case 5:totalBill += price[4]*quantity; break;
            case 6:totalBill += price[5]*quantity; break;
            case 7:totalBill += price[6]*quantity; break;
            case 8:totalBill += price[7]*quantity; break;
            case 9:totalBill += price[8]*quantity; break;
            case 10:totalBill += price[9]*quantity; break;
            default :System.out.println("Invalid item Number!");
        
            
        }
        System.out.println("Do you want to add more items ?(Y/N");
        choice =sc.next().charAt(0);

    }while(choice == 'Y'  || choice == 'y');

    System.out.println("---------------------");
    double gst = totalBill *0.05;
    double finalbill =totalBill +gst;
   System.out.printf("Total bill :%.2f\n",totalBill);
    System.out.printf("Total amount to be paid with gst :%.2f\n",finalbill);
    System.out.printf("Thank you for visiting!");
    sc.close();
    }

}
