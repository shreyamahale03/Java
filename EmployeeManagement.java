import java.util.*;
class Emp{
    double salary;
    String name;

    Emp(double salary,String name){
        this.salary=salary;
        this.name =name;
    }
    void display(){
        System.out.println("Name of the Employee is:"+name);
        System.out.println("Salary of Employee is"+salary);

    }
}
class EmployeeManagement{
    public static void main(String args[]){
    Scanner sc =new Scanner(System.in);
    List<Emp>employees = new ArrayList<>();
    System.out.println("Enter number of employees:");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Dynamic input
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Employee " + (i + 1));

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();
            sc.nextLine(); // consume newline
           employees.add(new Emp(salary, name));

}
    System.out.println("Employee details:");
        for (Emp e : employees) {
            e.display();
        }
    }
}