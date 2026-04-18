import java.util.Scanner;
class Grocery {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the no.of items you bought:");
    int n =sc.nextInt();
    sc.nextLine();

    String[] itemname = new String[n];
    int[] quantity = new int[n];
    double[] price = new double[n];
    double[] total = new double[n];

    double grandtotal=0;

    for(int i=0;i<n;i++){
        System.out.println("Enter the details of item:"+(i+1));

        System.out.println("Enter item name:");
        itemname[i] = sc.nextLine();

        System.out.print("Enter Quantity:");
        quantity[i] = sc.nextInt();

        System.out.print("Enter the price of item:");
        price[i] = sc.nextDouble();
        sc.nextLine();
        
        total[i]=quantity[i]*price[i];
        grandtotal += total[i];

        
    }

    double discount = 0;
    if(grandtotal>3000){
        discount = grandtotal * 0.10;
        }
    double finalAmount = grandtotal - discount;
    System.out.print("-----Grocery Bill-------");
    System.out.printf("%-15s %-10s %-10s %-10s\n", "Item", "Qty", "Price", "Total");

    for(int i=0;i<n;i++){
         System.out.printf("%-15s %-10d %-10.2f %-10.2f\n",
            itemname[i], quantity[i], price[i], total[i]);
    }
    System.out.println("-----------------------------------");
        System.out.println("Total Amount: " + grandtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);

        sc.close();
        


    

    


    }
}
