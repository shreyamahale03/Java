import java.util.*;
class Vehicles{
    String brand;
    int speed;
    String fuelType;
    double milege;

    static{
        System.out.println("Fleet Management System Initialized");
    }
    {
        System.out.println("Vehicle object created");
    }
    Vehicles(String brand, int speed, String fuelType, double milege){
        this.brand=brand;
        this.speed=speed;
        this.fuelType=fuelType;
        this.milege=milege;

    }
    public void UpdateSpeed(int newSpeed){
        if(newSpeed<0){
            System.out.println("Invalid speed");
            return;
        }
        this.speed=newSpeed;

    }
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Mileage: " + milege);
    }

}
class Car extends Vehicles{
    Car(String brand, int speed, String fuelType, double milege){
        super(brand, speed, fuelType, milege);
}

public void displayDetails(){
    System.out.println("\n-----Car Details-----");
    super.displayDetails();
}
}
class Bike extends Vehicles{
    Bike(String brand, int speed, String fuelType, double milege){
        super(brand, speed, fuelType, milege);
}

public void displayDetails(){
    System.out.println("\n-----Bike Details-----");
    super.displayDetails();
}

}

class fleet{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        try{
            System.out.println("Choose vehicle type:");
            System.out.println("1.Car");
            System.out.println("2.Bike");

            int ch=sc.nextInt();
            System.out.print("Enter Brand: ");
            String brand = sc.next();

            System.out.print("Enter Speed: ");
            int speed = sc.nextInt();

            System.out.print("Enter Fuel Type: ");
            String fuel = sc.next();

            System.out.print("Enter Mileage: ");
            double mileage = sc.nextDouble();

            Vehicles v;
            if(ch==1){
                v = new Car(brand, speed, fuel, mileage);
            }else if(ch==2){
                v = new Bike(brand, speed, fuel, mileage);
            }else{
                throw new IllegalArgumentException("Invalid vehicle type");
            }
            System.out.println("Enter new Speed");
            int newSpeed =sc.nextInt();
            v.UpdateSpeed(newSpeed);
            v.displayDetails();
        }
        catch(InputMismatchException e){
            System.out.println("Invalid input type!");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println("Something went wrong");
        }
        sc.close();
    }
}