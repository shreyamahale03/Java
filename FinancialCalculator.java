import java.util.*;
class Finance{
    public static<T extends Number> void Calculate(List<T>data){
        double sum=0;
        for(T num:data){
            sum+=num.doubleValue();
        }

        System.out.println("Sum of Finances is:"+sum);
        System.out.println("Avg of Finances is:"+sum/data.size());
        System.out.println("------------------------------");


    }
}
class FinancialCalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer>list1 =new ArrayList<>();
        System.out.println("Enter the no. integer numbers:");
        int n= sc.nextInt();
         System.out.println("Enter the integer numbers:");
        for(int i=0;i<n;i++){
            list1.add(sc.nextInt());
            sc.nextLine();

        }
        List<Double>list2 =new ArrayList<>();
        System.out.println("Enter the no.Double numbers:");
        int d= sc.nextInt();
         System.out.println("Enter the double numbers:");
        for(int i=0;i<d;i++){
            list2.add(sc.nextDouble());
            sc.nextLine();

        }
        System.out.println("Transaction Report:");
        Finance.Calculate(list1);

        System.out.println("Salaries Report:");
        Finance.Calculate(list2);
        sc.close();
    }
}
