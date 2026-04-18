import java.util.*;

class Emp{
    int empId;
    static int counter =500;

    Emp(){
        counter++;
        this.empId =counter;
        
    }
    void display(){
        System.out.println("Employee id "+empId);
        System.out.println("Total employee id"+counter);
    }


}
class EmpId{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no.of Employees");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
        System.out.print("Enter Employee ID: ");
        
        
        Emp e =new Emp();
        e.display();
        }
          System.out.println("Total Employees: " + Emp.counter);
    }
}