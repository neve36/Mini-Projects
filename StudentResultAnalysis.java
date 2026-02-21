import java.util.Scanner;

public class StudentResultAnalysis 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int total = 0;
        int subjects = 5;
        boolean passAll = true;

        System.out.println("Enter marks for 5 subjects:");

        for (int i = 1; i <= subjects; i++) 
	{
            int mark = sc.nextInt();
            total += mark;              
            passAll = passAll && (mark >= 50);   
        }

        double average = (double) total / subjects;
        String result = (passAll && average >= 50) ? "PASS" : "FAIL";

        char grade = (average >= 75) ? 'A' :
                     (average >= 60) ? 'B' :
                     (average >= 50) ? 'C' : 'F';

        System.out.println("\n----- STUDENT RESULT -----");
        System.out.println("Name        : " + name);
        System.out.println("Total Marks : " + total);
        System.out.println("Average     : " + average);
        System.out.println("Result      : " + result);
        System.out.println("Grade       : " + grade);

        sc.close();
    }
}