import java.util.*;
class EmpManagement{
    int EmpId;
    String name;
    Double Salary;
    static int totalEmployees = 0;

    EmpManagement(int EmpId,String name, double Salary){
        this.EmpId = EmpId;
        this.name = name;
        this.Salary = Salary;
        totalEmployees++;
    }
    double calculateSalary(){
        double hra = 0.20*Salary;
        double da = 0.10 * Salary;  // 10% DA
        double ta = 0.05 * Salary;
        return Salary+hra+da+ta; 
    }
    static void displayEmployeedetails(){
        System.out.println("Total no.of Employees are:"+totalEmployees);
    }
     double calculateSalary(double bonusAmount) {
        return calculateSalary() + bonusAmount; // default allowances + bonus
    }

    void displaySalary() {
        System.out.println("Employee: " + name);
        System.out.println("Basic Salary: " + Salary);
        System.out.println("Total Salary with default allowances: " + calculateSalary());
    }
}
class Employee{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);

        List<EmpManagement>employees= new ArrayList<>();
        System.out.println("ENter number of Employees:");
        int n=sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n;i++){
           
            System.out.println("\nEmployee " + (i + 1) + " details:");
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Basic Salary: ");
            double basic = sc.nextDouble();
            sc.nextLine(); // consume newline

            employees.add(new EmpManagement(id, name, basic));
        }
        for(EmpManagement e :employees){
            e.displaySalary();
        }
        EmpManagement.displayEmployeedetails();

    }
}