import java.util.Scanner;

public class StudentResult{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll no: ");
        int roll = sc.nextInt();

        int[] marks =new int[5];
        int total =0;

        for(int i=0;i<5;i++){
            System.out.print("Enter the marks of Subject "+(i+1)+":");
            marks[i]= sc.nextInt();
            total+= marks[i];

        }
        double average= total/5.0;
        double percentage = (total/500.0) * 100;

        String grade;
        if(percentage >=90){
            grade = "A";
        }else if(percentage >=75){
            grade ="B";
        }
        else if(percentage >=60){
            grade ="C";
        }
        else if(percentage >=40){
            grade ="D";
        }else{
            grade = "Fail";
        }

        System.out.println("\n---- Student Result ----");
        System.out.println("Name: "+name);
        System.out.println("Roll No:"+roll);
        System.out.println("Total marks:"+ total);
        System.out.println("Average:"+ average);
        System.out.println("Percentage:"+percentage+"%");
        System.out.println("Grade: "+grade);

        sc.close();

    }
    
    
}