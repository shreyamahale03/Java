import java.util.*;

class Online{
    int orderId;
    String name;
    int Items;
    double price;

    Online(int orderId,String name,int Items,double price){
        this.orderId = orderId;
        this.name = name;
        this.Items = Items;
        this.price = price;
    }
    double calculateBill(){
        double totalbill = Items * price;
        return totalbill;
    }
    double billWithgst(){
        double total =calculateBill();
        double gst= total *0.18;
        return total+gst;
    }
    void display(){
        System.out.println("order id of the item is:"+orderId);
        System.out.println("Order name of the item:"+name);
        System.out.println("Items in the order:"+Items);
        System.out.println("Price of items is:"+price);
        System.out.println("Total bill is "+calculateBill());
        System.out.println("final bill with gst is "+billWithgst());
    }

}
class OnlineOrder{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the no.of Orders");
        int n=sc.nextInt();

         Online[] orders = new Online[n];
        for(int i=0;i<n;i++){
            System.out.println("enter the product name");
            String name = sc.next();
            sc.nextLine();

            System.out.println("enter the order id");
            int orderId=sc.nextInt();

            System.out.println("enter the Items");
            int Items =sc.nextInt();

            System.out.println("Enter the Price:");
            double price = sc.nextDouble();
             orders[i] = new Online(orderId, name, Items,price);

        }
        System.out.println("\n----- Order Details -----");
        for (Online o:orders){
            o.display();
        }
      
        sc.close();
    }
}