import java.util.Scanner;

class Calculators{
    String customer_name;
    String consumer_name;
    int units;

    Calculators(String customer_name, String consumer_name,int units){
            this.customer_name=customer_name;
            this.consumer_name=consumer_name;
            this.units=units;
    }

double Calculatebill(){
    double total=0;
    if(units<=100){
        total=units*5;

    }else if(units<=200){
        total=units*7;
    }else{
        total=units*10;
    }
    if(total>1500){
        total=total+(total*0.05);
    }
    return total;

    }
    void display(){
        double total=Calculatebill();
        
        System.out.println("Customer name :"+customer_name);
        System.out.println("Consumer name :"+consumer_name);
        System.out.println("Total units Consumed :"+units);
        if(total>1500){
            System.out.println("Surcharge applied:5%");
        }else{
            System.out.println("Surcharge applied:No");
        }

        System.out.print("Total Bill Rs :"+total);
    }


}
class Calculator{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customer_name = sc.nextLine();

        System.out.print("Enter consumer name: ");
        String consumer_name = sc.nextLine();

        System.out.print("Enter units: ");
        int units = sc.nextInt();

        Calculators c = new Calculators(customer_name, consumer_name, units);
        c.display();
    }
}