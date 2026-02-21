import java.util.Scanner;

class Student
{
    static String collegeName;
    static String department;
    static int counter;
    int rollNo;
    String name;

    static
    {
        collegeName = "KGCAS";
        department = "Computer Science";
        counter = 1000;
        System.out.println("College Registration System Initialized");
    }

    Student(String name)
    {
        this.name = name;
        counter++;
        rollNo = counter;
    }

    void display()
    {
        System.out.println("---- STUDENT DETAILS ----");
        System.out.println("Roll No     : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("College     : " + collegeName);
        System.out.println("Department  : " + department);
        System.out.println("-------------------------");
    }
}

public class StudentRegistration
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        Student students[] = new Student[n];

        for(int i=0;i<n;i++)
        {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            students[i] = new Student(name);
        }

        for(Student s:students)
        {
            s.display();
        }
    }
}
