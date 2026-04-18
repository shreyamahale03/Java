import java.util.*;

class Ticket{
    int ticketid;
    String name;
    String Source;
    String Destination;
    double fare;

    Ticket(int ticketid,String name,String Source,String Destination,double fare){
        this.ticketid =ticketid;
        this.name = name;
        this.Source = Source;
        this.Destination =Destination;
        this.fare = fare;
    }
    void updateFare(double newFare){
        this.fare = newFare;

    }
    void display(){
        System.out.println("Ticket id:"+ticketid);
        System.out.println("Name :"+name);
        System.out.println("Source :"+Source);
        System.out.println("Destination :"+Destination);
        System.out.println("Fare: " + fare);
    }
}
class Transport{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        List<Ticket> transports =new ArrayList<>();
        int ch;
        do{
            System.out.println("1.Book Ticket");
            System.out.println("2. Update Fare");
            System.out.println("3. Display All Tickets");
            System.out.println("4. Calculate Total Fare");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            switch(ch){
                case 1:
                    System.out.println("Enter the ticket id:");
                    int ticketid =sc.nextInt();

                    sc.nextLine();
                    System.out.println("Enter the Passenger name:");
                    String name = sc.nextLine();
                    System.out.println("Enter the Source name:");
                    String Source = sc.nextLine();
                    
                    System.out.println("Enter the Destination name:");
                    String Destination= sc.nextLine();

                    System.out.println("Enter the Fare:");
                    double fare = sc.nextDouble();
                    transports.add(new Ticket(ticketid,name,Source,Destination,fare));
                    System.out.println("Ticket booked Successfully");
                    break;

                case 2:
                    System.out.println("Enter the ticket id you want to update fare:");
                    int id =sc.nextInt();
                    boolean found=false;
                    for(Ticket t:transports){
                        if(t.ticketid==id){
                            System.out.println("Enter the new fare:");
                            double newFare =sc.nextDouble();
                            t.updateFare(newFare);
                            System.out.println("Fare updated Successfully\n");
                            found =true;
                            break;
                        }
                    }
                    if(!found){
                        System.out.println("Ticket id not found!\n");

                    }
                    break;
                case 3:
                    System.out.println("------Display ticket details------");
                    for(Ticket t:transports){
                        t.display();
                    }
                    break;
                case 4:
                    double totalfare=0;
                    for(Ticket t:transports){
                        totalfare+=t.fare;
                    }
                    System.out.println("Total Fare of all bookings: " + totalfare + "\n");
                    break;
                case 5:
                    System.out.println("Invalid choice! Try again.\n");


            }


        }while(ch!=5);
        sc.close();
    }
}