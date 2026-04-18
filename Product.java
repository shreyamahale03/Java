import java.util.*;
class Inventory{
    int productid;
    String name;
    double price;
    int quantity;

    Inventory(int productid, String name, double price,int quantity){
        this.productid = productid;
        this.name = name;
        this.price =price;
        this.quantity =quantity;
    }

    void UpdateStock(int quantity){
        this.quantity = quantity;
    }
    void updatePrice(double price){
        this.price =price;
    }
    void updatePrice(double price, double discount){
        this.price = price - (price * discount / 100);
    }
    double getStockValue(){
        return price*quantity;
    }
    public void display(){
        System.out.println("Product id of the product is:"+productid);
        System.out.println("Product name is:"+name);
        System.out.println("The price of the product is :"+price);
        System.out.println("quantity of the product is:"+quantity);
        System.out.println("The stock value is:"+getStockValue());
    }
}
class Product {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        List<Inventory>products = new ArrayList<>();
        System.out.println("Enter the no.of products:");
        int n= sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.println("\nEnter details for product " + (i + 1));
            System.out.println("Enter the product id:");
            int productid = sc.nextInt();

            System.out.println("Enter the name of the product:");
            String name =sc.next();

            System.out.println("Enter the price of the product:");
            double price=sc.nextDouble();

            System.out.println("Enter the quantity of product:");
            int quantity= sc.nextInt();

            products.add(new Inventory(productid,name,price,quantity));


        }
        System.out.println("Do you want to apply discount to any Product?(Yes/No)");
        String ch =sc.nextLine();

        if(ch.equalsIgnoreCase("yes")){
            System.out.println("Enter the product id to apply discount:");
            int pid = sc.nextInt();
            System.out.print("Enter discount percentage: ");
            double discount = sc.nextDouble();


            for(Inventory p:products){
                if(p.productid==pid){
                    p.updatePrice(p.price,discount);
                    System.out.println("Discount updated Successfully!");
                    break;
                }
            }
        }
        double totalInventoryValue=0;
        System.out.println("-------Product Details--------");
        for(Inventory p:products){
            p.display();
            totalInventoryValue+=p.getStockValue();
        }

        System.out.println("Total Inventory Value :"+totalInventoryValue);
    }

    
}