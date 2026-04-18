import java.util.*;
class StudentMarks{
    public static void main(String[] args) {
        
    
    Scanner sc =new Scanner(System.in);
    int [][]marks= new int[3][3];
    for(int i=0;i<3;i++){
        System.out.println("Enter the no.of Students:"+(i+1));
        for(int j=0;j<3;j++){
            marks[i][j] = sc.nextInt();
        }
    }
       System.out.println("\nStudent\tSub1\tSub2\tSub3\tTotal\tAverage");
       for(int i=0;i<3;i++){
        int total =0;
            for(int j=0;j<3;j++){
                System.out.print(marks[i][j] + "\t");
                total+=marks[i][j];
            }
            double avg = total/3;
            System.out.print(total + "\t" + avg);
            System.out.println();
       }
}
}