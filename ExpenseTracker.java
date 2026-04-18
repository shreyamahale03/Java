import java.util.Scanner;


class ExpenseTracker{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int expenses[]=new int[7];

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int dayofHighest=0;

        

        System.out.println("Enter expenses for 7 days:");

        // Input expenses
        for (int i = 0; i <7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            expenses[i] = sc.nextInt();
            total +=expenses[i];

            if(expenses[i]>highest){
                highest=expenses[i];
                dayofHighest=i+1;
            }

            if(expenses[i]<lowest){
                lowest = expenses[i];
            }


    }
            double avg = total/7;
            System.out.println("---------------Display Expenses----------");
            System.out.println("Total weekly expense of a person is :"+ total);    
            System.out.println("Highest expense of a person is :" +highest);
          
          
            System.out.println("lowest expense of a person is :" +lowest);
            System.out.println("Average of expenses is :"+ avg);
            System.out.println("Day with highest expense: Day " + dayofHighest);
            sc.close();
    }
}
