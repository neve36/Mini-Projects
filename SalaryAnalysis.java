import java.util.Scanner;

public class SalaryAnalysis
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String name;
        double basic,hra,da,tax,totalSalary,netSalary;
        char grade;

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        basic = sc.nextDouble();

        hra = basic*0.20;
        da = basic*0.10;
        totalSalary = basic+hra+da;

        if(totalSalary>=50000 && totalSalary<=100000)
            tax = totalSalary*0.10;
        else if(totalSalary>100000)
            tax = totalSalary*0.20;
        else
            tax = 0;
        netSalary = totalSalary-tax;

        grade = (netSalary>=80000) ? 'A' :
        (netSalary>=50000) ? 'B' :
        (netSalary>=30000) ? 'C' : 'D';

        System.out.println("\n----- EMPLOYEE SALARY REPORT -----");
        System.out.println("Name         : " + name);
        System.out.println("Basic Salary : " + basic);
        System.out.println("HRA          : " + hra);
        System.out.println("DA           : " + da);
        System.out.println("Total Salary : " + totalSalary);
        System.out.println("Tax Deducted : " + tax);
        System.out.println("Net Salary   : " + netSalary);
        System.out.println("Grade        : " + grade);
        System.out.println("----------------------------------");
    }
}
