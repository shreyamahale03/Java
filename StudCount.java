import java.util.*;

class Stud{
    String name;
    int roll;
    static int totalStudents =0;
    Stud(String name, int roll){
        this.name =name;
        this.roll =roll;
        totalStudents++;

    }
    void display(){
        System.out.println("Name of the Student is:"+name);
        System.out.println("Roll number if the student is"+roll);

    }
    static void displaytotal(){
        System.out.println("Total no.of Students are:"+totalStudents);

    }
}
class StudCount{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the no of students:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.println("Enter the name of student is:"+(i+1));
            String name =sc.nextLine();
            sc.nextLine();
            System.out.println("Enter the roll of Student is :"+(i+1));
            int roll =sc.nextInt();
            

            Stud s =new Stud(name, roll);
            s.display();
        }
        Stud.displaytotal();
    }
}