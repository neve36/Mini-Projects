import java.util.Scanner;

public class StudentAttendanceManagementSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        System.out.print("Enter total working days: ");
        int totalDays = sc.nextInt();
        int[] attendance = new int[students];
        System.out.println("Enter attendance (days present) for each student:");

        for (int i = 0; i < students; i++) 
	{
            System.out.print("Student " + (i + 1) + ": ");
            attendance[i] = sc.nextInt();
        }

        System.out.println("\n------ ATTENDANCE REPORT ------");
        System.out.println("Total Working Days: " + totalDays);
        System.out.println("--------------------------------");

        for (int i = 0; i < students; i++) 
	{

            double percentage = ((double) attendance[i] / totalDays) * 100;

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Days Present : " + attendance[i]);
            System.out.printf("Attendance %% : %.2f\n", percentage);

            if (percentage >= 75)
            {
                System.out.println("Eligibility  : ELIGIBLE");
            } 
	    else 
	    {
                System.out.println("Eligibility  : NOT ELIGIBLE");
            }

            System.out.println("--------------------------------");
        }

        sc.close();
    }
}