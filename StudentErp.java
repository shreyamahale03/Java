import java.util.*;

class Contact{
    String phone;
    String email;
    Contact(String phone, String email) {
        this.phone = phone;
        this.email = email;
    }

    public void displayContact() {
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}
class Student {
    int roll;
    int[] marks;
    String name;
    Contact contact;
    static int totalStudents=0;

    Student(int roll, String name,int[] marks, Contact contact ){
        this.roll=roll;
        this.marks=marks;
        this.contact=contact;
        totalStudents++;
    }

    public int getTotal(){
        int sum=0;
        for(int m:marks){
           sum+=m;
        }
        return sum;

    }
    public void display() {
        System.out.println("--------Student report--------");
        System.out.println("Name: " +name );
        System.out.println("Roll: " + roll);
        contact.displayContact();
    }
    public double average(){
        double avg= (double)getTotal()/marks.length;
        return avg;

    }
    public String generateReport(){
        StringBuilder sb = new StringBuilder();
        sb.append("-------------Student Details-------------");
        sb.append("/n").append("Roll no:").append(roll).append("/n");
        sb.append("/n").append("ContactDteails").append(contact);
        sb.append("Marks");
        for(int m:marks)
        {
            sb.append(m).append(" ");
        }
        sb.append("\nTotal").append(getTotal());
        sb.append("Average").append(getTotal());
        return sb.toString();
    }
   

    
}
class StudentErp{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of students");
        int n = sc.nextInt();

        Student[] students= new Student[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the Student details:"+(i+1));
            System.out.println("Enter the roll no");
            int roll =sc.nextInt();
            System.out.println("Enter the student name:");
            String name = sc.next();
            System.out.println("Enter the no.of subjects ");
            int sub =sc.nextInt();

            int marks[] =new int[sub];
            for(int j=0;j<sub;j++){
                System.out.println("Enter the marks of subject:"+(j+1)+" ");
                marks[j] = sc.nextInt();

            }
            System.out.print("Phone: ");
            String phone = sc.next();

            System.out.print("Email: ");
            String email = sc.next();

            
            Contact contact = new Contact(phone, email);

            
            students[i] = new Student(roll, name, marks, contact);
        }
        for(Student s:students){
            s.display();
        }
        System.out.println("\nTotal Students: " + Student.totalStudents);

        sc.close();
    }
    }
