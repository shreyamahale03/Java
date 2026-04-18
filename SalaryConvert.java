import java.util.*;

class SalaryConvert{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Salary:");

        double salary=sc.nextDouble();

        int intSalary= (int)salary;
        
        float floatSalary = (float)salary;

        System.out.println("salary in double is :"+salary);
        System.out.println("salary in int is :"+intSalary);
        System.out.println("salary in float is :"+floatSalary);
    
        double lossInFloat = salary - floatSalary;
        double lossInInt = salary - intSalary;

        System.out.println("\nPrecision loss when converting to float: " + lossInFloat);
        System.out.println("Precision loss when converting to int: " + lossInInt);
    }
}