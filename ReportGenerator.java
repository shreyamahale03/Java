import java.util.*;

class Report{
    public static<T> void generateReport(List<T> data){
       
        System.out.println("----------------------------Report-----------------------------");
       
        
            for(T item: data){
                System.out.printf("%-15s",item);
            

            }
          
    }
}

    
class ReportGenerator {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the no.of Employees:");
        int n =sc.nextInt();
        sc.nextLine();
        List<String>names = new ArrayList<>();

        System.out.println("Enter the name of Employees:");
        for(int i=0;i<n;i++){
            names.add(sc.nextLine());
        }
       System.out.print("Enter number of sales values: ");
        int s = sc.nextInt();
        List<Integer>sales = new ArrayList<>();
        

        System.out.println("Enter sales values:");
        for (int i = 0; i < s; i++) {
            sales.add(sc.nextInt());
        }
        System.out.println("Enter the no.of Products:");
        int p =sc.nextInt();
        sc.nextLine();
        List<Integer>productid= new ArrayList<>();

        System.out.println("Enter the product no.:");
        for(int i=0;i<p;i++){
           productid.add(sc.nextInt());
        }
        Report.generateReport(names);
        Report.generateReport(productid);
        Report.generateReport(sales);
        sc.close();
    }

    
}
