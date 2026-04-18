import java.util.Scanner;

class EmpSalary {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no.of Employees:");
        int n = sc.nextInt();

        String Ename[] = new String[n];
        int id[] = new int[n];
        double[] Salary = new double[n];

        System.out.print("Enter HRA percentage: ");
        double hraPercent = sc.nextDouble();

        System.out.print("Enter DA percentage: ");
        double daPercent = sc.nextDouble();

        sc.nextLine(); 

        for (int i = 0; i < n; i++) {

            System.out.println("\n--------Enter the Employee data-------");

            System.out.println("Enter the Employee name: ");
            Ename[i] = sc.nextLine();

            System.out.println("Enter the Employee id:");
            id[i] = sc.nextInt();

            System.out.println("Enter the Employee Salary:");
            Salary[i] = sc.nextDouble();

            sc.nextLine(); // clear buffer again

            double hra = Salary[i] * hraPercent / 100;
            double da = Salary[i] * daPercent / 100;
            double pf = Salary[i] * 12 / 100;

            double gross = Salary[i] + hra + da;
            double netSalary = gross - pf;

            System.out.println("\n-----Salary Details------");
            System.out.println("Employee name: " + Ename[i]);
            System.out.println("Employee id: " + id[i]);
            System.out.println("Basic Salary: " + Salary[i]);
            System.out.println("HRA: " + hra);
            System.out.println("DA: " + da);
            System.out.println("PF: " + pf);
            System.out.println("Gross Salary: " + gross);
            System.out.println("Net Salary: " + netSalary);
        }

        sc.close();
    }
}