import java.util.*;
class Course{
    int CourseId;
    String CourseName;
    double fees;

    Course(int CourseId, String CourseName,double fees){
        this.CourseId = CourseId;
        this.CourseName = CourseName;
        this.fees = fees;
    }
    void displayCourse() {
        System.out.println(CourseId + " - " + CourseName+" + " +fees);
    }

}
class Student{
    int studentId;
    String studentName;
    List<Course>courses;
    Student(int studentId, String studentName){
        this.studentId =studentId;
        this.studentName =studentName;
        courses = new ArrayList<>();
    }
    void enroll(Course c){
        courses.add(c);
    }
    void displayStudent(){
        System.out.println("Student id "+studentId);
        System.out.print("Student Name:"+studentName);
        for(Course c:courses){
            c.displayCourse();
        }
    }

}
class CourseManagement{
    
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the no.of Students:");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];
        for(int i=0;i<n;i++){
            System.out.println("\nEnter details for Student " + (i + 1));
            System.out.println("Enter the Student name");
            String studentName = sc.next();
           
            System.out.println("Enter the Student id");
            int studentId = sc.nextInt();
        
        students[i]= new Student(studentId, studentName);
        System.out.println("Enter the no.of courses:");
        int c = sc.nextInt();
        for(int j=0;j<c;j++){
            System.out.println("Enter course "+(j+1));

            System.out.print("Course id:");
            int cid = sc.nextInt();
            sc.nextLine();

            System.out.print("Course Name:");
            String cname =sc.nextLine();

            System.out.print("Course Fees");
            double fees = sc.nextDouble();



            Course course =new Course(cid,cname,fees);
            students[i].enroll(course);
        }
    }

    System.out.println("-----------Student Details------------");
    for(Student s:students){
        s.displayStudent();
    }
}
}